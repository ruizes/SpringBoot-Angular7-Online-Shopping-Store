package me.zhulin.shopapi.service;

import com.paypal.api.payments.Payment;
import com.paypal.base.rest.PayPalRESTException;
import me.zhulin.shopapi.entity.PaymentInfo;
import me.zhulin.shopapi.entity.OrderMain;

/**
 * Payment service interface
 * Created By Zhu Lin on 2025/01/01.
 */
public interface PaymentService {

    /**
     * Create a PayPal payment
     * @param orderMain Order information
     * @param cancelUrl Cancel URL
     * @param successUrl Success URL
     * @return PayPal payment object
     * @throws PayPalRESTException PayPal REST exception
     */
    Payment createPayment(OrderMain orderMain, String cancelUrl, String successUrl) throws PayPalRESTException;

    /**
     * Execute a PayPal payment
     * @param paymentId Payment ID
     * @param payerId Payer ID
     * @return PayPal payment object
     * @throws PayPalRESTException PayPal REST exception
     */
    Payment executePayment(String paymentId, String payerId) throws PayPalRESTException;

    /**
     * Save payment information to database
     * @param paymentInfo Payment information
     * @return Saved payment information
     */
    PaymentInfo savePaymentInfo(PaymentInfo paymentInfo);

    /**
     * Find payment information by order ID
     * @param orderId Order ID
     * @return Payment information
     */
    PaymentInfo findByOrderId(Long orderId);

    /**
     * Update payment status
     * @param paymentId Payment ID
     * @param status New status
     */
    void updatePaymentStatus(String paymentId, Integer status);
}
