package me.zhulin.shopapi.service;

import me.zhulin.shopapi.entity.Review;
import me.zhulin.shopapi.entity.ReviewReply;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface ReviewService {
    Review createReview(Review review);
    Review updateReview(Long reviewId, Review review);
    void deleteReview(Long reviewId);
    Review getReviewById(Long reviewId);
    Page<Review> getReviewsByProductId(String productId, Pageable pageable);
    Page<Review> getReviewsByUserId(String userId, Pageable pageable);
    Map<String, Object> getProductRatingSummary(String productId);
    
    ReviewReply addReplyToReview(Long reviewId, ReviewReply reply);
    ReviewReply updateReply(Long replyId, ReviewReply reply);
    void deleteReply(Long replyId);
    ReviewReply getReplyById(Long replyId);
}
