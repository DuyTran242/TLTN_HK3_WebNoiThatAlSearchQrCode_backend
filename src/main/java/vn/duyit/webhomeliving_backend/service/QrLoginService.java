package vn.duyit.webhomeliving_backend.service;

import vn.duyit.webhomeliving_backend.dto.QrApproveDTO;
import vn.duyit.webhomeliving_backend.dto.QrGenerateDTO;
import vn.duyit.webhomeliving_backend.dto.QrStatusDTO;

public interface QrLoginService {
    QrGenerateDTO generateQrToken();
    QrStatusDTO checkQrStatus(String token);
    boolean approveQrToken(QrApproveDTO approveDTO);
}