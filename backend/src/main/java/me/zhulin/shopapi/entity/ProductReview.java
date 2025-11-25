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
import java.util.Set;

/**
 * Product review entity
 * Created By Zhu Lin on 2025/01/01.
 */
@Entity
@Data
@DynamicUpdate
public class ProductReview implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long reviewId;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductInfo productInfo;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Rating from 1 to 5
    @NotNull
    private Integer rating;

    // Review content
    @NotNull
    @Size(min = 1, max = 1000)
    private String content;

    // Review status: 0-pending, 1-approved, 2-rejected
    @NotNull
    private Integer status;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;

    // Review images
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "productReview")
    private Set<ReviewImage> reviewImages;

    // Admin replies
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "productReview")
    private Set<ReviewReply> reviewReplies;
}
