package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.ProductReview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Product Review Repository
 * Created By Zhu Lin on 1/1/2019.
 */
public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {
    
    Page<ProductReview> findByProductInfoProductId(String productId, Pageable pageable);
    
    Page<ProductReview> findByUserEmail(String userEmail, Pageable pageable);
}
