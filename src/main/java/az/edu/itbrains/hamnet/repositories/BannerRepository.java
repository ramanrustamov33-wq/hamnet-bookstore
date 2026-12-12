package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Banner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BannerRepository extends JpaRepository<Banner, Long> {
}
