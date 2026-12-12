package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
}
