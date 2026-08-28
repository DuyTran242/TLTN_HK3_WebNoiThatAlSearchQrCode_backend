package vn.duyit.webhomeliving_backend.specification;

import org.springframework.data.jpa.domain.Specification;
import vn.duyit.webhomeliving_backend.entity.Product;
import vn.duyit.webhomeliving_backend.dto.AiSearchCriteriaDTO;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ProductSpecification {

    public static Specification<Product> getSearchCriteria(AiSearchCriteriaDTO criteria) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Chỉ lấy các sản phẩm đang hiển thị kinh doanh (status = 1)
            predicates.add(cb.equal(root.get("status"), 1));

            // 1. Tìm kiếm theo danh mục (Liên kết sang bảng Category)
            if (criteria.getCategoryName() != null && !criteria.getCategoryName().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.join("category").get("name")),
                        "%" + criteria.getCategoryName().toLowerCase() + "%"));
            }

            // 2. Tìm kiếm theo Thương hiệu (Brand)
            if (criteria.getBrand() != null && !criteria.getBrand().isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("brand")), criteria.getBrand().toLowerCase()));
            }

            // 3. Tìm kiếm theo Chất liệu (Material)
            if (criteria.getMaterial() != null && !criteria.getMaterial().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("material")), "%" + criteria.getMaterial().toLowerCase() + "%"));
            }

            // 4. Lọc theo khoảng giá
            if (criteria.getMinPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), criteria.getMinPrice()));
            }
            if (criteria.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), criteria.getMaxPrice()));
            }

            // 5. Tìm kiếm từ khóa text còn lại trên tên hoặc mô tả sản phẩm
            if (criteria.getKeyword() != null && !criteria.getKeyword().isEmpty()) {
                Predicate nameLike = cb.like(cb.lower(root.get("name")), "%" + criteria.getKeyword().toLowerCase() + "%");
                Predicate descLike = cb.like(cb.lower(root.get("description")), "%" + criteria.getKeyword().toLowerCase() + "%");
                predicates.add(cb.or(nameLike, descLike));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}