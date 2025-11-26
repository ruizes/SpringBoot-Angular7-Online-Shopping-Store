package me.zhulin.shopapi.service.impl;

import me.zhulin.shopapi.entity.ProductReview;
import me.zhulin.shopapi.exception.MyException;
import me.zhulin.shopapi.repository.ProductReviewRepository;
import me.zhulin.shopapi.service.ProductReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Product Review Service Implementation
 * Created By Zhu Lin on 1/1/2019.
 */
@Service
public class ProductReviewServiceImpl implements ProductReviewService {
    
    @Autowired
    private ProductReviewRepository productReviewRepository;

    @Override
    @Transactional
    public ProductReview addReview(ProductReview productReview) {
        return productReviewRepository.save(productReview);
    }

    @Override
    public Page<ProductReview> getReviewsByProductId(String productId, Pageable pageable) {
        return productReviewRepository.findByProductInfoProductId(productId, pageable);
    }

    @Override
    public Page<ProductReview> getReviewsByUserEmail(String userEmail, Pageable pageable) {
        return productReviewRepository.findByUserEmail(userEmail, pageable);
    }

    @Override
    public ProductReview getReviewById(Long reviewId) {
        return productReviewRepository.findById(reviewId)
                .orElseThrow(() -> new MyException("Review not found"));
    }

    @Override
    @Transactional
    public ProductReview updateReview(ProductReview productReview) {
        ProductReview existingReview = getReviewById(productReview.getReviewId());
        existingReview.setRating(productReview.getRating());
        existingReview.setComment(productReview.getComment());
        existingReview.setImages(productReview.getImages());
        return productReviewRepository.save(existingReview);
    }

    @Override
    @Transactional
    public void deleteReview(Long reviewId) {
        ProductReview review = getReviewById(reviewId);
        productReviewRepository.delete(review);
    }
}
