package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Banner;
import az.edu.itbrains.hamnet.models.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Blog, Long> {
    Blog findBySlug(String slug);

}
