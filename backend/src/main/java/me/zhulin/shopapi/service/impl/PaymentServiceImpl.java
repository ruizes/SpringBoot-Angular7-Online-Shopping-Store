package me.zhulin.shopapi.service.impl;

import com.paypal.api.payments.*;
import com.paypal.base.rest.APIContext;
import com.paypal.base.rest.PayPalRESTException;
import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.entity.PaymentInfo;
import me.zhulin.shopapi.enums.OrderStatusEnum;
import me.zhulin.shopapi.exception.MyException;
import me.zhulin.shopapi.repository.OrderRepository;
import me.zhulin.shopapi.repository.PaymentInfoRepository;
import me.zhulin.shopapi.service.PaymentService;
import me.zhulin.shopapi.vo.response.PaymentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Payment Service Implementation
 * Created By Zhu Lin on 1/1/2019.
 */
@Service
public class PaymentServiceImpl implements PaymentService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private PaymentInfoRepository paymentInfoRepository;
    
    @Value("${paypal.client.id}")
    private String clientId;
    
    @Value("${paypal.client.secret}")
    private String clientSecret;
    
    @Value("${paypal.mode}")
    private String mode;
    
    @Value("${paypal.redirect.url.success}")
    private String successUrl;
    
    @Value("${paypal.redirect.url.cancel}")
    private String cancelUrl;

    @Override
    @Transactional
    public PaymentResponse createPayment(OrderMain orderMain) {
        try {
            APIContext apiContext = new APIContext(clientId, clientSecret, mode);
            
            // Create payment details
            Amount amount = new Amount();
            amount.setCurrency("USD");
            amount.setTotal(orderMain.getOrderAmount().toString());
            
            Transaction transaction = new Transaction();
            transaction.setAmount(amount);
            transaction.setDescription("Order Payment: " + orderMain.getOrderId());
            
            List<Transaction> transactions = new ArrayList<>();
            transactions.add(transaction);
            
            Payer payer = new Payer();
            payer.setPaymentMethod("paypal");
            
            RedirectUrls redirectUrls = new RedirectUrls();
            redirectUrls.setCancelUrl(cancelUrl + "/" + orderMain.getOrderId());
            redirectUrls.setReturnUrl(successUrl + "/" + orderMain.getOrderId());
            
            Payment payment = new Payment();
            payment.setIntent("sale");
            payment.setPayer(payer);
            payment.setTransactions(transactions);
            payment.setRedirectUrls(redirectUrls);
            
            // Create payment
            Payment createdPayment = payment.create(apiContext);
            
            // Save payment info
            PaymentInfo paymentInfo = new PaymentInfo(createdPayment.getId(), orderMain.getOrderId().toString(), "PayPal", "CREATED", 
                    createdPayment.getLinks().stream()
                            .filter(link -> "approval_url".equals(link.getRel()))
                            .findFirst()
                            .orElseThrow(() -> new MyException("Approval URL not found"))
                            .getHref());
            paymentInfoRepository.save(paymentInfo);
            
            // Return payment response
            return new PaymentResponse(paymentInfo.getPaymentUrl(), paymentInfo.getPaymentId(), paymentInfo.getOrderId(), paymentInfo.getStatus());
            
        } catch (PayPalRESTException e) {
            throw new MyException("Failed to create PayPal payment: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public OrderMain handlePaymentCallback(Map<String, String> params) {
        try {
            String paymentId = params.get("paymentId");
            String payerId = params.get("PayerID");
            String orderId = params.get("orderId");
            
            if (paymentId == null || payerId == null || orderId == null) {
                throw new MyException("Invalid payment callback parameters");
            }
            
            // Get payment info
            PaymentInfo paymentInfo = paymentInfoRepository.findByPaymentId(paymentId);
            if (paymentInfo == null || !paymentInfo.getOrderId().equals(orderId)) {
                throw new MyException("Payment info not found or mismatch");
            }
            
            // Execute payment
            APIContext apiContext = new APIContext(clientId, clientSecret, mode);
            Payment payment = new Payment();
            payment.setId(paymentId);
            PaymentExecution paymentExecution = new PaymentExecution();
            paymentExecution.setPayerId(payerId);
            Payment executedPayment = payment.execute(apiContext, paymentExecution);
            
            // Update payment info
            paymentInfo.setStatus(executedPayment.getState());
            paymentInfo.setPayerId(payerId);
            paymentInfo.setTransactionId(executedPayment.getTransactions().get(0).getRelatedResources().get(0).getSale().getId());
            paymentInfoRepository.save(paymentInfo);
            
            // Update order status
            OrderMain orderMain = orderRepository.findByOrderId(Long.parseLong(orderId));
            if (orderMain == null) {
                throw new MyException("Order not found");
            }
            
            if ("approved".equals(executedPayment.getState())) {
                orderMain.setOrderStatus(OrderStatusEnum.FINISHED.getCode()); // Assuming FINISHED is the paid status
            } else {
                orderMain.setOrderStatus(OrderStatusEnum.CANCELED.getCode());
            }
            
            orderRepository.save(orderMain);
            
            return orderMain;
            
        } catch (PayPalRESTException e) {
            throw new MyException("Failed to execute PayPal payment: " + e.getMessage());
        }
    }

    @Override
    public boolean checkPaymentStatus(OrderMain orderMain) {
        PaymentInfo paymentInfo = paymentInfoRepository.findByOrderId(orderMain.getOrderId().toString());
        if (paymentInfo == null) {
            return false;
        }
        
        try {
            APIContext apiContext = new APIContext(clientId, clientSecret, mode);
            Payment payment = Payment.get(apiContext, paymentInfo.getPaymentId());
            
            // Update payment info if status changed
            if (!payment.getState().equals(paymentInfo.getStatus())) {
                paymentInfo.setStatus(payment.getState());
                paymentInfoRepository.save(paymentInfo);
                
                // Update order status
                if ("approved".equals(payment.getState())) {
                    orderMain.setOrderStatus(OrderStatusEnum.FINISHED.getCode());
                } else if ("canceled".equals(payment.getState())) {
                    orderMain.setOrderStatus(OrderStatusEnum.CANCELED.getCode());
                }
                orderRepository.save(orderMain);
            }
            
            return "approved".equals(payment.getState());
            
        } catch (PayPalRESTException e) {
            throw new MyException("Failed to check PayPal payment status: " + e.getMessage());
        }
    }
}
