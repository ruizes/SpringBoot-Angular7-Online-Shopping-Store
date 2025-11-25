package me.zhulin.shopapi.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Review reply entity
 * Created By Zhu Lin on 2025/01/01.
 */
@Entity
@Data
@DynamicUpdate
public class ReviewReply implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long replyId;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "review_id")
    private ProductReview productReview;

    // Admin user who replied
    @NotNull
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private User admin;

    // Reply content
    @NotNull
    @Size(min = 1, max = 500)
    private String content;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;
}
