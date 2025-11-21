package me.zhulin.shopapi.service.impl;

import me.zhulin.shopapi.entity.Review;
import me.zhulin.shopapi.entity.ReviewReply;
import me.zhulin.shopapi.exception.MyException;
import me.zhulin.shopapi.repository.ReviewRepository;
import me.zhulin.shopapi.repository.ReviewReplyRepository;
import me.zhulin.shopapi.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ReviewReplyRepository reviewReplyRepository;

    @Override
    @Transactional
    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    @Transactional
    public Review updateReview(Long reviewId, Review review) {
        Review existingReview = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new MyException("Review not found"));
        existingReview.setRating(review.getRating());
        existingReview.setComment(review.getComment());
        existingReview.setImages(review.getImages());
        return reviewRepository.save(existingReview);
    }

    @Override
    @Transactional
    public void deleteReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new MyException("Review not found"));
        reviewRepository.delete(review);
    }

    @Override
    public Review getReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId)
                .orElseThrow(() -> new MyException("Review not found"));
    }

    @Override
    public Page<Review> getReviewsByProductId(String productId, Pageable pageable) {
        return reviewRepository.findByProductId(productId, pageable);
    }

    @Override
    public Page<Review> getReviewsByUserId(String userId, Pageable pageable) {
        return reviewRepository.findByUserId(userId, pageable);
    }

    @Override
    public Map<String, Object> getProductRatingSummary(String productId) {
        Map<String, Object> summary = new HashMap<>();
        Double averageRating = reviewRepository.findAverageRatingByProductId(productId);
        Long reviewCount = reviewRepository.findReviewCountByProductId(productId);
        summary.put("averageRating", averageRating != null ? averageRating : 0.0);
        summary.put("reviewCount", reviewCount != null ? reviewCount : 0);
        return summary;
    }

    @Override
    @Transactional
    public ReviewReply addReplyToReview(Long reviewId, ReviewReply reply) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new MyException("Review not found"));
        reply.setReview(review);
        return reviewReplyRepository.save(reply);
    }

    @Override
    @Transactional
    public ReviewReply updateReply(Long replyId, ReviewReply reply) {
        ReviewReply existingReply = reviewReplyRepository.findById(replyId)
                .orElseThrow(() -> new MyException("Reply not found"));
        existingReply.setReplyContent(reply.getReplyContent());
        return reviewReplyRepository.save(existingReply);
    }

    @Override
    @Transactional
    public void deleteReply(Long replyId) {
        ReviewReply reply = reviewReplyRepository.findById(replyId)
                .orElseThrow(() -> new MyException("Reply not found"));
        reviewReplyRepository.delete(reply);
    }

    @Override
    public ReviewReply getReplyById(Long replyId) {
        return reviewReplyRepository.findById(replyId)
                .orElseThrow(() -> new MyException("Reply not found"));
    }
}
