package vn.duyit.webhomeliving_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String brand;
    private String material;
    private String color;
    private Integer stockQuantity;
    private String base64Image; // Chứa chuỗi Base64 của ảnh chính
    private Float aiScore;       // Trọng số ưu tiên cá nhân hóa từ Collaborative Filtering
}