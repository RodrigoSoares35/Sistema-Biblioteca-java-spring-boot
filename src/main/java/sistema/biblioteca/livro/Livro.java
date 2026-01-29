
package sistema.biblioteca.livro;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;
import lombok.Data;
import sistema.biblioteca.emprestimos.Emprestimo;
@Data
@Entity
@Table(name="livro")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String nomeLivro;
  
    private String autor;
   
    private String categoria;
    
    @Column(unique=true, nullable = false)
    private String localizacao;
    
    private boolean disponivel = true;

    @OneToMany(mappedBy = "livro")
    private List<Emprestimo> emprestimos;
    
}
