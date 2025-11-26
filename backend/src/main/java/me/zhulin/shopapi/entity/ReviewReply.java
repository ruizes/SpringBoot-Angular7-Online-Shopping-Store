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
 * Review Reply Entity
 * Created By Zhu Lin on 1/1/2019.
 */
@Entity
@Data
@NoArgsConstructor
@DynamicUpdate
public class ReviewReply implements Serializable {
    private static final long serialVersionUID = 1357924680L;

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long replyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "review_id")
    private ProductReview productReview;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private User admin;

    @NotEmpty
    private String replyContent;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;

    public ReviewReply(ProductReview productReview, User admin, String replyContent) {
        this.productReview = productReview;
        this.admin = admin;
        this.replyContent = replyContent;
    }
}
