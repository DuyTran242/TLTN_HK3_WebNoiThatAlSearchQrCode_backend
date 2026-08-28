package vn.duyit.webhomeliving_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.duyit.webhomeliving_backend.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByNameContaining(String keyword);
    // THÊM HÀM NÀY ĐỂ PHÂN TRANG:
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
    // BỔ SUNG HÀM NÀY ĐỂ TÌM THEO BRAND VÀ PHÂN TRANG:
    Page<Product> findByBrand(String brand, Pageable pageable);
    // Kế thừa sẵn hàm findAll(Pageable pageable) từ JpaRepository
    // Bạn có thể thêm hàm tìm kiếm theo tên nếu muốn:
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
    // Spring Data JPA sẽ tự động build câu query: SELECT * FROM products WHERE has_serial = true
    List<Product> findByHasSerialTrue();
    @Query("SELECT DISTINCT p FROM Product p " +
            "LEFT JOIN FETCH p.images " +
            "LEFT JOIN p.category c " +
            "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.material) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.color) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchBySemanticAttributes(@Param("keyword") String keyword);

}