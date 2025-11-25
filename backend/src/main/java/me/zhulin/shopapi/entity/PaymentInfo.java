package me.zhulin.shopapi.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Payment information entity
 * Created By Zhu Lin on 2025/01/01.
 */
@Entity
@Data
@DynamicUpdate
public class PaymentInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long paymentId;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "order_id")
    private OrderMain orderMain;

    @NotNull
    private BigDecimal amount;

    // Payment method: PayPal, Stripe, etc.
    @NotNull
    private String paymentMethod;

    // Transaction ID from payment gateway
    private String transactionId;

    // Payment status
    @NotNull
    private Integer paymentStatus;

    // Payment gateway response
    private String responseData;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;
}
