package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.ReviewReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Review reply repository
 * Created By Zhu Lin on 2025/01/01.
 */
@Repository
public interface ReviewReplyRepository extends JpaRepository<ReviewReply, Long> {

    /**
     * Find replies by review ID
     * @param reviewId Review ID
     * @return List of review replies
     */
    List<ReviewReply> findByProductReviewReviewId(Long reviewId);
}
