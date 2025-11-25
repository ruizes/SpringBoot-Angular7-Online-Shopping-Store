package me.zhulin.shopapi.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Review image entity
 * Created By Zhu Lin on 2025/01/01.
 */
@Entity
@Data
public class ReviewImage implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long imageId;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "review_id")
    private ProductReview productReview;

    // Image URL
    @NotNull
    private String imageUrl;

    // Image order
    private Integer imageOrder;

    @CreationTimestamp
    private LocalDateTime createTime;
}
