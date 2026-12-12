package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String username);
    User findByConfirmationToken(String token);

}
