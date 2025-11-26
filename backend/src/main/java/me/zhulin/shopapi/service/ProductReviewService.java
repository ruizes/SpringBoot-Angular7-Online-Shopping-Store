package me.zhulin.shopapi.service;

import me.zhulin.shopapi.entity.ProductReview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Product Review Service Interface
 * Created By Zhu Lin on 1/1/2019.
 */
public interface ProductReviewService {
    
    /**
     * Add a new product review
     * @param productReview the product review to add
     * @return the saved product review
     */
    ProductReview addReview(ProductReview productReview);
    
    /**
     * Get product reviews by product ID
     * @param productId the product ID
     * @param pageable pagination information
     * @return page of product reviews
     */
    Page<ProductReview> getReviewsByProductId(String productId, Pageable pageable);
    
    /**
     * Get product reviews by user email
     * @param userEmail the user email
     * @param pageable pagination information
     * @return page of product reviews
     */
    Page<ProductReview> getReviewsByUserEmail(String userEmail, Pageable pageable);
    
    /**
     * Get a product review by ID
     * @param reviewId the review ID
     * @return the product review
     */
    ProductReview getReviewById(Long reviewId);
    
    /**
     * Update a product review
     * @param productReview the product review to update
     * @return the updated product review
     */
    ProductReview updateReview(ProductReview productReview);
    
    /**
     * Delete a product review
     * @param reviewId the review ID
     */
    void deleteReview(Long reviewId);
}
