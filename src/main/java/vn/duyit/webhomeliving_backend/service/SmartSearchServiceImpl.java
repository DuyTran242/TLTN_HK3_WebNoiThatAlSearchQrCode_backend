package vn.duyit.webhomeliving_backend.service;

import vn.duyit.webhomeliving_backend.dto.ProductSearchDTO;
import vn.duyit.webhomeliving_backend.entity.Product;
import vn.duyit.webhomeliving_backend.entity.ProductImage;
import vn.duyit.webhomeliving_backend.entity.RecommendationLog;
import vn.duyit.webhomeliving_backend.repository.ProductRepository;
import vn.duyit.webhomeliving_backend.repository.RecommendationLogRepository;
import vn.duyit.webhomeliving_backend.service.SmartSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SmartSearchServiceImpl implements SmartSearchService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private RecommendationLogRepository recommendationLogRepository;

    @Override
    public List<ProductSearchDTO> executeAiHybridSearch(String query, Long userId) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }

        // BƯỚC 1: Content Filtering - Truy vết từ khóa ngữ nghĩa đa trường thông tin
        List<Product> matchedProducts = productRepository.searchBySemanticAttributes(query.trim());

        // Khởi tạo bảng bản đồ điểm số mặc định ban đầu cho các sản phẩm tìm thấy là 0.0
        Map<Long, Float> productAiScoreMap = new HashMap<>();
        for (Product prod : matchedProducts) {
            productAiScoreMap.put(prod.getId(), 0.0f);
        }

        // BƯỚC 2: Neighborhood-Based Collaborative Filtering - Re-ranking cá nhân hóa dữ liệu
        if (userId != null) {
            List<RecommendationLog> userAiLogs = recommendationLogRepository.findByUserId(userId);
            // Ánh xạ điểm dự đoán hành vi láng giềng từ AI vào tập ứng viên tìm kiếm được
            for (RecommendationLog log : userAiLogs) {
                if (productAiScoreMap.containsKey(log.getProduct().getId())) {
                    productAiScoreMap.put(log.getProduct().getId(), log.getScore());
                }
            }
        }

        // BƯỚC 3: Ánh xạ cấu trúc DTO, bóc tách ảnh đại diện Base64 chính xác và thực hiện sắp xếp thứ tự
        return matchedProducts.stream()
                .map(product -> {
                    ProductSearchDTO dto = new ProductSearchDTO();
                    dto.setId(product.getId());
                    dto.setName(product.getName());
                    dto.setDescription(product.getDescription());
                    dto.setPrice(product.getPrice());
                    dto.setBrand(product.getBrand());
                    dto.setMaterial(product.getMaterial());
                    dto.setColor(product.getColor());
                    dto.setStockQuantity(product.getStockQuantity());

                    // Gắn điểm số AI Match thu được vào DTO
                    dto.setAiScore(productAiScoreMap.get(product.getId()));

                    // Tìm ảnh chính (isPrimary == 1) nằm trong mảng danh sách product_images liên kết
                    String finalBase64Img = null;
                    if (product.getImages() != null && !product.getImages().isEmpty()) {
                        // Tìm ảnh được đánh dấu là ảnh chính trước
                        Optional<ProductImage> primaryImg = product.getImages().stream()
                                .filter(img -> img.getIsPrimary() != null && img.getIsPrimary() == 1)
                                .findFirst();

                        if (primaryImg.isPresent()) {
                            finalBase64Img = primaryImg.get().getImageUrl();
                        } else {
                            // Nếu không tìm thấy ảnh chính, lấy tạm ảnh đầu tiên làm ảnh đại diện hiển thị
                            finalBase64Img = product.getImages().get(0).getImageUrl();
                        }
                    }
                    dto.setBase64Image(finalBase64Img);

                    return dto;
                })
                // Thuật toán Re-ranking: Điểm AI cao nhất xếp lên trên đầu, nếu bằng điểm nhau xếp theo tên chữ cái alphabet
                .sorted((prod1, prod2) -> {
                    int compareScore = Float.compare(prod2.getAiScore(), prod1.getAiScore());
                    if (compareScore != 0) {
                        return compareScore;
                    }
                    return prod1.getName().compareTo(prod2.getName());
                })
                .collect(Collectors.toList());
    }
}