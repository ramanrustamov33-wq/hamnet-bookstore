package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.About;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AboutRepository extends JpaRepository<About,Long> {
}
