package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import az.edu.itbrains.hamnet.models.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByProductId(Long productId);
}
