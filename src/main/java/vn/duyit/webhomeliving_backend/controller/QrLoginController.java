package vn.duyit.webhomeliving_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.duyit.webhomeliving_backend.dto.QrApproveDTO;
import vn.duyit.webhomeliving_backend.dto.QrGenerateDTO;
import vn.duyit.webhomeliving_backend.dto.QrStatusDTO;
import vn.duyit.webhomeliving_backend.service.QrLoginService;

@RestController
@RequestMapping("/api/auth/qr")
public class QrLoginController {

    @Autowired
    private QrLoginService qrLoginService;

    @PostMapping("/generate")
    public ResponseEntity<QrGenerateDTO> generateQrToken() {
        return ResponseEntity.ok(qrLoginService.generateQrToken());
    }

    @GetMapping("/check-status")
    public ResponseEntity<QrStatusDTO> checkQrStatus(@RequestParam String token) {
        return ResponseEntity.ok(qrLoginService.checkQrStatus(token));
    }

    @PostMapping("/approve")
    public ResponseEntity<Boolean> approveQrToken(@RequestBody QrApproveDTO approveDTO) {
        return ResponseEntity.ok(qrLoginService.approveQrToken(approveDTO));
    }
}