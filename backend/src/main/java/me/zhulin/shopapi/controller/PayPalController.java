package me.zhulin.shopapi.controller;

import com.paypal.orders.Order;
import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.enums.OrderStatusEnum;
import me.zhulin.shopapi.exception.MyException;
import me.zhulin.shopapi.repository.OrderRepository;
import me.zhulin.shopapi.service.PayPalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/paypal")
public class PayPalController {

    @Autowired
    private PayPalService payPalService;

    @Autowired
    private OrderRepository orderRepository;

    @PostMapping("/create/{orderId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Order> createPayment(@PathVariable Long orderId) throws IOException {
        OrderMain orderMain = orderRepository.findByOrderId(orderId);
        if (orderMain == null) {
            return ResponseEntity.notFound().build();
        }
        if (!orderMain.getOrderStatus().equals(OrderStatusEnum.NEW.getCode())) {
            throw new MyException("Order status is not new");
        }
        Order order = payPalService.createOrder(orderMain);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/capture/{orderId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Order> capturePayment(@PathVariable String orderId) throws IOException {
        Order order = payPalService.captureOrder(orderId);
        if (order.status().equals("COMPLETED")) {
            String referenceId = order.purchaseUnits().get(0).referenceId();
            payPalService.updateOrderStatus(referenceId, OrderStatusEnum.FINISHED);
        }
        return ResponseEntity.ok(order);
    }

    @GetMapping("/order/{orderId}")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'EMPLOYEE', 'MANAGER')")
    public ResponseEntity<Order> getOrderDetails(@PathVariable String orderId) throws IOException {
        Order order = payPalService.getOrderDetails(orderId);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/success")
    public ResponseEntity<String> paymentSuccess(@RequestParam("token") String token) {
        try {
            Order order = payPalService.getOrderDetails(token);
            if (order.status().equals("COMPLETED")) {
                String referenceId = order.purchaseUnits().get(0).referenceId();
                payPalService.updateOrderStatus(referenceId, OrderStatusEnum.FINISHED);
                return ResponseEntity.ok("Payment successful");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Payment not completed");
            }
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to process payment");
        }
    }

    @GetMapping("/cancel")
    public ResponseEntity<String> paymentCancel() {
        return ResponseEntity.ok("Payment canceled");
    }
}
