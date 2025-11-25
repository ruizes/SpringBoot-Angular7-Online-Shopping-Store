package me.zhulin.shopapi.api;

import me.zhulin.shopapi.entity.ProductReview;
import me.zhulin.shopapi.entity.ReviewImage;
import me.zhulin.shopapi.entity.ReviewReply;
import me.zhulin.shopapi.enums.ReviewStatusEnum;
import me.zhulin.shopapi.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Review API controller
 * Created By Zhu Lin on 2025/01/01.
 */
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    /**
     * Submit a product review
     * @param productReview Product review
     * @return Saved product review
     */
    @PostMapping
    public ResponseEntity<ProductReview> submitReview(@RequestBody ProductReview productReview) {
        // Set default status to pending
        productReview.setStatus(ReviewStatusEnum.PENDING.getCode());
        ProductReview savedReview = reviewService.saveReview(productReview);
        return ResponseEntity.ok(savedReview);
    }

    /**
     * Upload review images
     * @param reviewImages List of review images
     * @return List of saved review images
     */
    @PostMapping("/images")
    public ResponseEntity<List<ReviewImage>> uploadReviewImages(@RequestBody List<ReviewImage> reviewImages) {
        List<ReviewImage> savedImages = reviewImages.stream()
                .map(reviewService::saveReviewImage)
                .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(savedImages);
    }

    /**
     * Add a review reply
     * @param reviewReply Review reply
     * @return Saved review reply
     */
    @PostMapping("/replies")
    public ResponseEntity<ReviewReply> addReviewReply(@RequestBody ReviewReply reviewReply) {
        ReviewReply savedReply = reviewService.saveReviewReply(reviewReply);
        return ResponseEntity.ok(savedReply);
    }

    /**
     * Get reviews by product ID
     * @param productId Product ID
     * @param status Review status (optional)
     * @return List of product reviews
     */
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<ProductReview>> getReviewsByProductId(@PathVariable String productId, @RequestParam(required = false) String status) {
        ReviewStatusEnum reviewStatus = status != null ? ReviewStatusEnum.valueOf(status.toUpperCase()) : null;
        List<ProductReview> reviews = reviewService.findReviewsByProductId(productId, reviewStatus);
        return ResponseEntity.ok(reviews);
    }

    /**
     * Get reviews by user ID
     * @param userId User ID
     * @return List of product reviews
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProductReview>> getReviewsByUserId(@PathVariable Long userId) {
        List<ProductReview> reviews = reviewService.findReviewsByUserId(userId);
        return ResponseEntity.ok(reviews);
    }

    /**
     * Get review by ID
     * @param reviewId Review ID
     * @return Product review
     */
    @GetMapping("/{reviewId}")
    public ResponseEntity<ProductReview> getReviewById(@PathVariable Long reviewId) {
        ProductReview review = reviewService.findReviewById(reviewId);
        if (review == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(review);
    }

    /**
     * Update review status
     * @param reviewId Review ID
     * @param status New status
     * @return Updated product review
     */
    @PutMapping("/{reviewId}/status")
    public ResponseEntity<ProductReview> updateReviewStatus(@PathVariable Long reviewId, @RequestParam String status) {
        ReviewStatusEnum reviewStatus = ReviewStatusEnum.valueOf(status.toUpperCase());
        ProductReview updatedReview = reviewService.updateReviewStatus(reviewId, reviewStatus);
        if (updatedReview == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(updatedReview);
    }

    /**
     * Delete review by ID
     * @param reviewId Review ID
     * @return Response entity
     */
    @DeleteMapping("/{reviewId}")
    public ResponseEntity<Void> deleteReviewById(@PathVariable Long reviewId) {
        reviewService.deleteReviewById(reviewId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Calculate average rating for a product
     * @param productId Product ID
     * @return Average rating
     */
    @GetMapping("/product/{productId}/average-rating")
    public ResponseEntity<Map<String, Double>> calculateAverageRating(@PathVariable String productId) {
        Double averageRating = reviewService.calculateAverageRating(productId);
        Map<String, Double> response = Map.of("averageRating", averageRating);
        return ResponseEntity.ok(response);
    }
}
