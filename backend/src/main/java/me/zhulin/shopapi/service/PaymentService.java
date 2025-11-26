package me.zhulin.shopapi.service;

import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.vo.response.PaymentResponse;

import java.util.Map;

/**
 * Payment Service Interface
 * Created By Zhu Lin on 1/1/2019.
 */
public interface PaymentService {
    
    /**
     * Create payment for an order
     * @param orderMain the order to pay
     * @return payment response with payment URL and other info
     */
    PaymentResponse createPayment(OrderMain orderMain);
    
    /**
     * Handle payment callback from third-party payment gateway
     * @param params callback parameters
     * @return updated order main
     */
    OrderMain handlePaymentCallback(Map<String, String> params);
    
    /**
     * Check payment status of an order
     * @param orderMain the order to check
     * @return true if payment is successful, false otherwise
     */
    boolean checkPaymentStatus(OrderMain orderMain);
}
