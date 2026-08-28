package vn.duyit.webhomeliving_backend.controller;

import vn.duyit.webhomeliving_backend.dto.ProductSearchDTO;
import vn.duyit.webhomeliving_backend.service.SmartSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
// Cho phép React kết nối an toàn không bị chặn CORS
public class SmartSearchController {

    @Autowired
    private SmartSearchService smartSearchService;

    @GetMapping("/smart-ai")
    public ResponseEntity<List<ProductSearchDTO>> searchSmartAi(
            @RequestParam("query") String query,
            @RequestParam(value = "userId", required = false) Long userId) {

        List<ProductSearchDTO> results = smartSearchService.executeAiHybridSearch(query, userId);
        return ResponseEntity.ok(results);
    }
}