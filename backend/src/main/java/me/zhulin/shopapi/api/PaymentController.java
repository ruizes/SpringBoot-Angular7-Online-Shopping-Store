package me.zhulin.shopapi.api;

import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.service.OrderService;
import me.zhulin.shopapi.service.PaymentService;
import me.zhulin.shopapi.vo.response.PaymentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Payment Controller
 * Created By Zhu Lin on 1/1/2019.
 */
@RestController
@CrossOrigin
@RequestMapping("/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private OrderService orderService;

    /**
     * Create payment for an order
     * @param orderId the order ID
     * @return payment response with payment URL and other info
     */
    @PostMapping("/create/{orderId}")
    public ResponseEntity<PaymentResponse> createPayment(@PathVariable Long orderId) {
        OrderMain orderMain = orderService.findOne(orderId);
        PaymentResponse paymentResponse = paymentService.createPayment(orderMain);
        return ResponseEntity.ok(paymentResponse);
    }
    
    /**
     * Handle payment callback from PayPal
     * @param params callback parameters
     * @return redirect to success or error page
     */
    @GetMapping("/paypal/callback")
    public ResponseEntity<String> handlePayPalCallback(@RequestParam Map<String, String> params) {
        OrderMain updatedOrder = paymentService.handlePaymentCallback(params);
        if (updatedOrder.getOrderStatus() == 1) { // Assuming 1 is PAID status
            return ResponseEntity.ok("Payment successful! Order ID: " + updatedOrder.getOrderId());
        } else {
            return ResponseEntity.badRequest().body("Payment failed! Order ID: " + updatedOrder.getOrderId());
        }
    }
    
    /**
     * Check payment status of an order
     * @param orderId the order ID
     * @return true if payment is successful, false otherwise
     */
    @GetMapping("/status/{orderId}")
    public ResponseEntity<Boolean> checkPaymentStatus(@PathVariable Long orderId) {
        OrderMain orderMain = orderService.findOne(orderId);
        boolean isPaid = paymentService.checkPaymentStatus(orderMain);
        return ResponseEntity.ok(isPaid);
    }
}
