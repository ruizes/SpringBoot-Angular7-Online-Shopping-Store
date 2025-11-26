package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.PaymentInfo;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Payment Info Repository
 * Created By Zhu Lin on 1/1/2019.
 */
public interface PaymentInfoRepository extends JpaRepository<PaymentInfo, Long> {
    
    PaymentInfo findByPaymentId(String paymentId);
    
    PaymentInfo findByOrderId(String orderId);
}
