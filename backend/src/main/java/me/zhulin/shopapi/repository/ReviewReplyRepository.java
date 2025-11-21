package me.zhulin.shopapi.repository;

import me.zhulin.shopapi.entity.ReviewReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ReviewReplyRepository extends JpaRepository<ReviewReply, Long> {
    List<ReviewReply> findByReviewId(Long reviewId);
    Page<ReviewReply> findByReviewId(Long reviewId, Pageable pageable);
}
