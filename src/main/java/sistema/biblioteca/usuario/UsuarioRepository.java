
package sistema.biblioteca.usuario;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository  extends JpaRepository<Usuario, Integer> {

     List<Usuario> findByNomeContaining(String nome);

     List<Usuario> findByCpfContaining(String cpf);
  
}
