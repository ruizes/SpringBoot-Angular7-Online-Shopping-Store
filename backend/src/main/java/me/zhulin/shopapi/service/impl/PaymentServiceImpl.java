package me.zhulin.shopapi.service.impl;

import com.paypal.api.payments.*;
import com.paypal.base.rest.APIContext;
import com.paypal.base.rest.PayPalRESTException;
import me.zhulin.shopapi.entity.PaymentInfo;
import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.enums.PaymentStatusEnum;
import me.zhulin.shopapi.repository.PaymentInfoRepository;
import me.zhulin.shopapi.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Payment service implementation
 * Created By Zhu Lin on 2025/01/01.
 */
@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private APIContext apiContext;

    @Autowired
    private PaymentInfoRepository paymentInfoRepository;

    @Override
    public Payment createPayment(OrderMain orderMain, String cancelUrl, String successUrl) throws PayPalRESTException {
        Amount amount = new Amount();
        amount.setCurrency("USD");
        amount.setTotal(String.format(Locale.US, "%.2f", orderMain.getOrderAmount()));

        Transaction transaction = new Transaction();
        transaction.setDescription("Order Payment");
        transaction.setAmount(amount);

        List<Transaction> transactions = new ArrayList<>();
        transactions.add(transaction);

        Payer payer = new Payer();
        payer.setPaymentMethod("paypal");

        Payment payment = new Payment();
        payment.setIntent("sale");
        payment.setPayer(payer);
        payment.setTransactions(transactions);

        RedirectUrls redirectUrls = new RedirectUrls();
        redirectUrls.setCancelUrl(cancelUrl);
        redirectUrls.setReturnUrl(successUrl);
        payment.setRedirectUrls(redirectUrls);

        return payment.create(apiContext);
    }

    @Override
    public Payment executePayment(String paymentId, String payerId) throws PayPalRESTException {
        Payment payment = new Payment();
        payment.setId(paymentId);

        PaymentExecution paymentExecution = new PaymentExecution();
        paymentExecution.setPayerId(payerId);

        return payment.execute(apiContext, paymentExecution);
    }

    @Override
    public PaymentInfo savePaymentInfo(PaymentInfo paymentInfo) {
        return paymentInfoRepository.save(paymentInfo);
    }

    @Override
    public PaymentInfo findByOrderId(Long orderId) {
        return paymentInfoRepository.findByOrderMainOrderId(orderId);
    }

    @Override
    public void updatePaymentStatus(String paymentId, Integer status) {
        PaymentInfo paymentInfo = paymentInfoRepository.findByTransactionId(paymentId);
        if (paymentInfo != null) {
            paymentInfo.setPaymentStatus(status);
            paymentInfoRepository.save(paymentInfo);
        }
    }
}
