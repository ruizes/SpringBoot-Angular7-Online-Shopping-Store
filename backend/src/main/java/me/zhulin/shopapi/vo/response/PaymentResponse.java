package me.zhulin.shopapi.vo.response;

import lombok.Data;

/**
 * Payment Response VO
 * Created By Zhu Lin on 1/1/2019.
 */
@Data
public class PaymentResponse {
    
    private String paymentUrl;
    private String paymentId;
    private String orderId;
    private String status;
    
    public PaymentResponse(String paymentUrl, String paymentId, String orderId, String status) {
        this.paymentUrl = paymentUrl;
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.status = status;
    }
}
