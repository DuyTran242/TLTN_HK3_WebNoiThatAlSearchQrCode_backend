package vn.duyit.webhomeliving_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QrApproveDTO {
    private String token;
    private Long userId;
}