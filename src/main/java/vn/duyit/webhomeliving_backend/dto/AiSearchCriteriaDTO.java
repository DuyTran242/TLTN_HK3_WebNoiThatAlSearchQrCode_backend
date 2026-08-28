package vn.duyit.webhomeliving_backend.dto;

import lombok.Data;

@Data
public class AiSearchCriteriaDTO {
    private String rawQuery;      // Câu tìm kiếm gốc của khách hàng
    private String keyword;       // Từ khóa cốt lõi đã sạch stop-words
    private String categoryName;  // Tên danh mục (Tivi, Tủ lạnh,...)
    private String brand;         // Thương hiệu (Samsung, LG, Sony,...)
    private String material;      // Chất liệu (Thép không gỉ, Nhựa,...)
    private Double minPrice;      // Khoảng giá thấp nhất
    private Double maxPrice;      // Khoảng giá cao nhất
}