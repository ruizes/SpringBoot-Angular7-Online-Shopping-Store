package me.zhulin.shopapi.service;

import me.zhulin.shopapi.entity.ProductReview;
import me.zhulin.shopapi.entity.ReviewImage;
import me.zhulin.shopapi.entity.ReviewReply;
import me.zhulin.shopapi.enums.ReviewStatusEnum;

import java.util.List;

/**
 * Review service interface
 * Created By Zhu Lin on 2025/01/01.
 */
public interface ReviewService {

    /**
     * Save a product review
     * @param productReview Product review
     * @return Saved product review
     */
    ProductReview saveReview(ProductReview productReview);

    /**
     * Save a review image
     * @param reviewImage Review image
     * @return Saved review image
     */
    ReviewImage saveReviewImage(ReviewImage reviewImage);

    /**
     * Save a review reply
     * @param reviewReply Review reply
     * @return Saved review reply
     */
    ReviewReply saveReviewReply(ReviewReply reviewReply);

    /**
     * Find reviews by product ID
     * @param productId Product ID
     * @param status Review status (optional)
     * @return List of product reviews
     */
    List<ProductReview> findReviewsByProductId(String productId, ReviewStatusEnum status);

    /**
     * Find reviews by user ID
     * @param userId User ID
     * @return List of product reviews
     */
    List<ProductReview> findReviewsByUserId(Long userId);

    /**
     * Find review by ID
     * @param reviewId Review ID
     * @return Product review
     */
    ProductReview findReviewById(Long reviewId);

    /**
     * Update review status
     * @param reviewId Review ID
     * @param status New status
     * @return Updated product review
     */
    ProductReview updateReviewStatus(Long reviewId, ReviewStatusEnum status);

    /**
     * Delete review by ID
     * @param reviewId Review ID
     */
    void deleteReviewById(Long reviewId);

    /**
     * Calculate average rating for a product
     * @param productId Product ID
     * @return Average rating
     */
    Double calculateAverageRating(String productId);
}
