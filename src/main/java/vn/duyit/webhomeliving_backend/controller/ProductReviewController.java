package vn.duyit.webhomeliving_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.duyit.webhomeliving_backend.dto.ReviewRequestDTO;
import vn.duyit.webhomeliving_backend.dto.ReviewResponseDTO;
import vn.duyit.webhomeliving_backend.service.ProductReviewService;

@RestController
@RequestMapping("/api/productsreview")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductReviewController {

    private final ProductReviewService reviewService;

    public ProductReviewController(ProductReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewResponseDTO> addReview(@RequestBody ReviewRequestDTO dto) {
        ReviewResponseDTO newReview = reviewService.addReview(dto);
        return ResponseEntity.ok(newReview);
    }
}