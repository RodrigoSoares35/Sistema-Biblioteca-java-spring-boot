
package sistema.biblioteca.emprestimos;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Integer> {

    List<Emprestimo> findByLivroId(Integer id);

    List<Emprestimo> findByUsuarioId(Integer usuario_id);
    
    
}
