package vn.duyit.webhomeliving_backend.service;

import vn.duyit.webhomeliving_backend.dto.ProductSearchDTO;
import java.util.List;

public interface SmartSearchService {
    List<ProductSearchDTO> executeAiHybridSearch(String query, Long userId);
}