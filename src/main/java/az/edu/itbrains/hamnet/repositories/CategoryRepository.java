package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository  extends JpaRepository<Category, Long> {
    List<Category> findAll();
    List<Category> findByIsPinnedTrue();

}
