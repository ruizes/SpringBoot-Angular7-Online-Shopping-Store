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
import java.util.Set;

/**
 * Product Review Entity
 * Created By Zhu Lin on 1/1/2019.
 */
@Entity
@Data
@NoArgsConstructor
@DynamicUpdate
public class ProductReview implements Serializable {
    private static final long serialVersionUID = 9876543210L;

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long reviewId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private ProductInfo productInfo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @NotNull
    private Integer rating;

    @NotEmpty
    private String comment;

    private String images;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "productReview")
    private Set<ReviewReply> replies;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;

    public ProductReview(ProductInfo productInfo, User user, Integer rating, String comment, String images) {
        this.productInfo = productInfo;
        this.user = user;
        this.rating = rating;
        this.comment = comment;
        this.images = images;
    }
}
