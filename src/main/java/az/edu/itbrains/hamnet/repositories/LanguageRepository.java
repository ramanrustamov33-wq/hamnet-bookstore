package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Language;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LanguageRepository extends JpaRepository<Language,Long> {
}
