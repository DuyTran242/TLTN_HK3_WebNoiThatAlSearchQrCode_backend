package vn.duyit.webhomeliving_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QrStatusDTO {
    private String status; // "PENDING", "SUCCESS", "EXPIRED"
    private Object userSession; // Chứa thông tin User khi đăng nhập thành công
}