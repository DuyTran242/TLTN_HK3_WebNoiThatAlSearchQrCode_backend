package vn.duyit.webhomeliving_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.duyit.webhomeliving_backend.dto.QrApproveDTO;
import vn.duyit.webhomeliving_backend.dto.QrGenerateDTO;
import vn.duyit.webhomeliving_backend.dto.QrStatusDTO;
import vn.duyit.webhomeliving_backend.entity.QrLoginToken;
import vn.duyit.webhomeliving_backend.entity.User;
import vn.duyit.webhomeliving_backend.repository.QrLoginTokenRepository;
import vn.duyit.webhomeliving_backend.repository.UserRepository;
import vn.duyit.webhomeliving_backend.service.QrLoginService;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class QrLoginServiceImpl implements QrLoginService {

    @Autowired
    private QrLoginTokenRepository qrTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public QrGenerateDTO generateQrToken() {
        String token = UUID.randomUUID().toString();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiredAt = now.plusMinutes(2);

        QrLoginToken qrLoginToken = new QrLoginToken();
        qrLoginToken.setToken(token);
        qrLoginToken.setCreatedAt(now);
        qrLoginToken.setExpiredAt(expiredAt);

        qrTokenRepository.save(qrLoginToken);

        return QrGenerateDTO.builder()
                .token(token)
                .expiredAt(expiredAt)
                .build();
    }

    @Override
    public QrStatusDTO checkQrStatus(String token) {
        QrLoginToken qrToken = qrTokenRepository.findByToken(token).orElse(null);

        if (qrToken == null || LocalDateTime.now().isAfter(qrToken.getExpiredAt())) {
            return QrStatusDTO.builder()
                    .status("EXPIRED")
                    .build();
        }

        if (qrToken.getUser() != null) {
            User user = qrToken.getUser();
            return QrStatusDTO.builder()
                    .status("SUCCESS")
                    .userSession(user)
                    .build();
        }

        return QrStatusDTO.builder()
                .status("PENDING")
                .build();
    }

    @Override
    @Transactional
    public boolean approveQrToken(QrApproveDTO approveDTO) {
        QrLoginToken qrToken = qrTokenRepository.findByToken(approveDTO.getToken()).orElse(null);
        if (qrToken == null || LocalDateTime.now().isAfter(qrToken.getExpiredAt())) {
            return false;
        }

        User user = userRepository.findById(approveDTO.getUserId()).orElse(null);
        if (user == null) {
            return false;
        }

        qrToken.setUser(user);
        qrTokenRepository.save(qrToken);
        return true;
    }
}