package me.zhulin.shopapi.service.impl;

import me.zhulin.shopapi.entity.ProductReview;
import me.zhulin.shopapi.entity.ReviewImage;
import me.zhulin.shopapi.entity.ReviewReply;
import me.zhulin.shopapi.enums.ReviewStatusEnum;
import me.zhulin.shopapi.repository.ProductReviewRepository;
import me.zhulin.shopapi.repository.ReviewImageRepository;
import me.zhulin.shopapi.repository.ReviewReplyRepository;
import me.zhulin.shopapi.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Review service implementation
 * Created By Zhu Lin on 2025/01/01.
 */
@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    @Autowired
    private ReviewImageRepository reviewImageRepository;

    @Autowired
    private ReviewReplyRepository reviewReplyRepository;

    @Override
    public ProductReview saveReview(ProductReview productReview) {
        return productReviewRepository.save(productReview);
    }

    @Override
    public ReviewImage saveReviewImage(ReviewImage reviewImage) {
        return reviewImageRepository.save(reviewImage);
    }

    @Override
    public ReviewReply saveReviewReply(ReviewReply reviewReply) {
        return reviewReplyRepository.save(reviewReply);
    }

    @Override
    public List<ProductReview> findReviewsByProductId(String productId, ReviewStatusEnum status) {
        if (status != null) {
            return productReviewRepository.findByProductInfoProductIdAndStatus(productId, status.getCode());
        } else {
            return productReviewRepository.findByProductInfoProductId(productId);
        }
    }

    @Override
    public List<ProductReview> findReviewsByUserId(Long userId) {
        return productReviewRepository.findByUserId(userId);
    }

    @Override
    public ProductReview findReviewById(Long reviewId) {
        Optional<ProductReview> optionalReview = productReviewRepository.findById(reviewId);
        return optionalReview.orElse(null);
    }

    @Override
    public ProductReview updateReviewStatus(Long reviewId, ReviewStatusEnum status) {
        ProductReview review = findReviewById(reviewId);
        if (review != null) {
            review.setStatus(status.getCode());
            return productReviewRepository.save(review);
        }
        return null;
    }

    @Override
    public void deleteReviewById(Long reviewId) {
        productReviewRepository.deleteById(reviewId);
    }

    @Override
    public Double calculateAverageRating(String productId) {
        List<ProductReview> reviews = productReviewRepository.findByProductInfoProductIdAndStatus(productId, ReviewStatusEnum.APPROVED.getCode());
        if (reviews.isEmpty()) {
            return 0.0;
        }
        double totalRating = reviews.stream()
                .mapToInt(ProductReview::getRating)
                .sum();
        return totalRating / reviews.size();
    }
}
