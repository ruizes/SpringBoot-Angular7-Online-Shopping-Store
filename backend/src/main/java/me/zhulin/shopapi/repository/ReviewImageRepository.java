package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.ReviewImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Review image repository
 * Created By Zhu Lin on 2025/01/01.
 */
@Repository
public interface ReviewImageRepository extends JpaRepository<ReviewImage, Long> {

    /**
     * Find images by review ID
     * @param reviewId Review ID
     * @return List of review images
     */
    List<ReviewImage> findByProductReviewReviewId(Long reviewId);
}
