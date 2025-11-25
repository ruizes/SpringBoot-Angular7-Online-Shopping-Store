package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.ProductReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Product review repository
 * Created By Zhu Lin on 2025/01/01.
 */
@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {

    /**
     * Find reviews by product ID
     * @param productId Product ID
     * @return List of product reviews
     */
    List<ProductReview> findByProductInfoProductId(String productId);

    /**
     * Find reviews by product ID and status
     * @param productId Product ID
     * @param status Review status
     * @return List of product reviews
     */
    List<ProductReview> findByProductInfoProductIdAndStatus(String productId, Integer status);

    /**
     * Find reviews by user ID
     * @param userId User ID
     * @return List of product reviews
     */
    List<ProductReview> findByUserId(Long userId);
}
