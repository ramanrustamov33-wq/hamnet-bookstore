package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Cashback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CashbackRepository extends JpaRepository<Cashback,Long> {
}
