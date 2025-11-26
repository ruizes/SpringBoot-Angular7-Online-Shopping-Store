package me.zhulin.shopapi.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Payment Info Entity
 * Created By Zhu Lin on 1/1/2019.
 */
@Entity
@Data
@NoArgsConstructor
@DynamicUpdate
public class PaymentInfo implements Serializable {
    private static final long serialVersionUID = 1234567890L;

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotEmpty
    private String paymentId;

    @NotEmpty
    private String orderId;

    @NotEmpty
    private String paymentMethod;

    @NotEmpty
    private String status;

    private String paymentUrl;

    private String payerId;

    private String transactionId;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;

    public PaymentInfo(String paymentId, String orderId, String paymentMethod, String status, String paymentUrl) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.paymentUrl = paymentUrl;
    }
}
