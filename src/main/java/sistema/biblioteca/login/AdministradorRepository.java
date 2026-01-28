
package sistema.biblioteca.login;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AdministradorRepository extends JpaRepository<Administrador, Integer>{
    
     Optional<Administrador> findByUsername(String username);
    
}
