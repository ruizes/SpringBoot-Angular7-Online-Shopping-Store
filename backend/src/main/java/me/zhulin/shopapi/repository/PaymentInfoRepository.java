package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.PaymentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Payment info repository
 * Created By Zhu Lin on 2025/01/01.
 */
@Repository
public interface PaymentInfoRepository extends JpaRepository<PaymentInfo, Long> {

    /**
     * Find payment info by order ID
     * @param orderId Order ID
     * @return Payment info
     */
    PaymentInfo findByOrderMainOrderId(Long orderId);

    /**
     * Find payment info by transaction ID
     * @param transactionId Transaction ID
     * @return Payment info
     */
    PaymentInfo findByTransactionId(String transactionId);
}
