package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Author;
import az.edu.itbrains.hamnet.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    List<Author> findAllByOrderByAuthorNameAsc();
    Optional<Author> findBySlugIgnoreCase(String slug);
}
