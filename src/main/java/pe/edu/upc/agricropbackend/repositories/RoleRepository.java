package pe.edu.upc.agricropbackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.agricropbackend.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

}
