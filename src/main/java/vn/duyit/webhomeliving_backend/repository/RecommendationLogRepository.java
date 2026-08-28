package vn.duyit.webhomeliving_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.duyit.webhomeliving_backend.entity.RecommendationLog;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

public interface RecommendationLogRepository extends JpaRepository<RecommendationLog, Long> {

    List<RecommendationLog> findByUserId(Long userId);
    @Query("SELECT r.score FROM RecommendationLog r WHERE r.user.id = :userId AND r.product.id = :productId ORDER BY r.createdAt DESC LIMIT 1")
    Optional<Float> findScoreByUserAndProduct(@Param("userId") Long userId, @Param("productId") Long productId);


}