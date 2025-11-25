package me.zhulin.shopapi.api;

import com.paypal.api.payments.Links;
import com.paypal.api.payments.Payment;
import com.paypal.base.rest.PayPalRESTException;
import me.zhulin.shopapi.entity.PaymentInfo;
import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.enums.OrderStatusEnum;
import me.zhulin.shopapi.enums.PaymentStatusEnum;
import me.zhulin.shopapi.service.OrderService;
import me.zhulin.shopapi.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Payment API controller
 * Created By Zhu Lin on 2025/01/01.
 */
@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private OrderService orderService;

    /**
     * Create a PayPal payment
     * @param orderId Order ID
     * @return Payment approval URL
     */
    @PostMapping("/create/{orderId}")
    public ResponseEntity<Map<String, String>> createPayment(@PathVariable Long orderId) {
        try {
            OrderMain orderMain = orderService.findOne(orderId);
            if (orderMain == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }

            String cancelUrl = "http://localhost:4200/payment/cancel";
            String successUrl = "http://localhost:4200/payment/success";

            Payment payment = paymentService.createPayment(orderMain, cancelUrl, successUrl);

            // Save payment information to database
            PaymentInfo paymentInfo = new PaymentInfo();
            paymentInfo.setOrderMain(orderMain);
            paymentInfo.setAmount(orderMain.getOrderAmount());
            paymentInfo.setPaymentMethod("PayPal");
            paymentInfo.setTransactionId(payment.getId());
            paymentInfo.setPaymentStatus(PaymentStatusEnum.PENDING.getCode());
            paymentService.savePaymentInfo(paymentInfo);

            // Get approval URL
            String approvalUrl = payment.getLinks().stream()
                    .filter(link -> "approval_url".equals(link.getRel()))
                    .findFirst()
                    .map(Links::getHref)
                    .orElse(null);

            Map<String, String> response = new HashMap<>();
            response.put("approvalUrl", approvalUrl);

            return ResponseEntity.ok(response);
        } catch (PayPalRESTException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Execute a PayPal payment
     * @param paymentId Payment ID
     * @param payerId Payer ID
     * @return Payment execution result
     */
    @PostMapping("/execute")
    public ResponseEntity<Map<String, String>> executePayment(@RequestParam String paymentId, @RequestParam String payerId) {
        try {
            Payment payment = paymentService.executePayment(paymentId, payerId);

            if ("approved".equals(payment.getState())) {
                // Update payment status
                paymentService.updatePaymentStatus(paymentId, PaymentStatusEnum.SUCCESS.getCode());

                // Update order status
                PaymentInfo paymentInfo = paymentService.findByOrderId(payment.getTransactions().get(0).getRelatedResources().get(0).getSale().getParentPayment());
                if (paymentInfo != null) {
                    OrderMain orderMain = paymentInfo.getOrderMain();
                    orderMain.setOrderStatus(OrderStatusEnum.FINISHED.getCode());
                    orderService.save(orderMain);
                }

                Map<String, String> response = new HashMap<>();
                response.put("status", "success");
                response.put("message", "Payment executed successfully");
                return ResponseEntity.ok(response);
            } else {
                // Update payment status to failed
                paymentService.updatePaymentStatus(paymentId, PaymentStatusEnum.FAILED.getCode());

                Map<String, String> response = new HashMap<>();
                response.put("status", "failed");
                response.put("message", "Payment execution failed");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (PayPalRESTException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Get payment information by order ID
     * @param orderId Order ID
     * @return Payment information
     */
    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentInfo> getPaymentByOrderId(@PathVariable Long orderId) {
        PaymentInfo paymentInfo = paymentService.findByOrderId(orderId);
        if (paymentInfo == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(paymentInfo);
    }
}
