package vn.duyit.webhomeliving_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.duyit.webhomeliving_backend.entity.QrLoginToken;

import java.util.Optional;

@Repository
public interface QrLoginTokenRepository extends JpaRepository<QrLoginToken, Long> {
    Optional<QrLoginToken> findByToken(String token);
    void deleteByToken(String token);
}