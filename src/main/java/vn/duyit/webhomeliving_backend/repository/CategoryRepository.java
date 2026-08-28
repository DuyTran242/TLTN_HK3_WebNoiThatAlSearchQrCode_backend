package vn.duyit.webhomeliving_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import vn.duyit.webhomeliving_backend.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}