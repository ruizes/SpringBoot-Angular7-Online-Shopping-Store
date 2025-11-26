package me.zhulin.shopapi.api;

import me.zhulin.shopapi.entity.ProductReview;
import me.zhulin.shopapi.service.ProductReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

/**
 * Product Review Controller
 * Created By Zhu Lin on 1/1/2019.
 */
@RestController
@CrossOrigin
@RequestMapping("/review")
public class ProductReviewController {
    
    @Autowired
    private ProductReviewService productReviewService;

    /**
     * Add a new product review
     * @param productReview the product review to add
     * @param principal the current user
     * @return the saved product review
     */
    @PostMapping("/add")
    public ResponseEntity<ProductReview> addReview(@RequestBody ProductReview productReview, Principal principal) {
        // Note: You may need to set the user and product info based on the current user and product ID
        ProductReview savedReview = productReviewService.addReview(productReview);
        return ResponseEntity.ok(savedReview);
    }
    
    /**
     * Get product reviews by product ID
     * @param productId the product ID
     * @param page the page number
     * @param size the page size
     * @return page of product reviews
     */
    @GetMapping("/product/{productId}")
    public ResponseEntity<Page<ProductReview>> getReviewsByProductId(@PathVariable String productId,
                                                                     @RequestParam(value = "page", defaultValue = "1") Integer page,
                                                                     @RequestParam(value = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<ProductReview> reviews = productReviewService.getReviewsByProductId(productId, pageable);
        return ResponseEntity.ok(reviews);
    }
    
    /**
     * Get product reviews by current user
     * @param page the page number
     * @param size the page size
     * @param principal the current user
     * @return page of product reviews
     */
    @GetMapping("/user")
    public ResponseEntity<Page<ProductReview>> getReviewsByUser(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                                               @RequestParam(value = "size", defaultValue = "10") Integer size,
                                                               Principal principal) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<ProductReview> reviews = productReviewService.getReviewsByUserEmail(principal.getName(), pageable);
        return ResponseEntity.ok(reviews);
    }
    
    /**
     * Get a product review by ID
     * @param reviewId the review ID
     * @return the product review
     */
    @GetMapping("/{reviewId}")
    public ResponseEntity<ProductReview> getReviewById(@PathVariable Long reviewId) {
        ProductReview review = productReviewService.getReviewById(reviewId);
        return ResponseEntity.ok(review);
    }
    
    /**
     * Update a product review
     * @param reviewId the review ID
     * @param productReview the product review to update
     * @return the updated product review
     */
    @PutMapping("/update/{reviewId}")
    public ResponseEntity<ProductReview> updateReview(@PathVariable Long reviewId, @RequestBody ProductReview productReview) {
        productReview.setReviewId(reviewId);
        ProductReview updatedReview = productReviewService.updateReview(productReview);
        return ResponseEntity.ok(updatedReview);
    }
    
    /**
     * Delete a product review
     * @param reviewId the review ID
     * @return success message
     */
    @DeleteMapping("/delete/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long reviewId) {
        productReviewService.deleteReview(reviewId);
        return ResponseEntity.ok("Review deleted successfully");
    }
}
