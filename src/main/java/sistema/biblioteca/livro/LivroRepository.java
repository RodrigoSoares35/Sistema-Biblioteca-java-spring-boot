
package sistema.biblioteca.livro;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {

    List<Livro> findByNomeLivroContaining(String nomeLivro);

    List<Livro> findByAutorContaining(String autor);

    List<Livro> findByCategoriaContaining(String categoria);
    
    
}
