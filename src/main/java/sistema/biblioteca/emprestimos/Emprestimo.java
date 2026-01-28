
package sistema.biblioteca.emprestimos;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import sistema.biblioteca.livro.Livro;

@Data
@Entity
@Table(name="emprestimo")
public class Emprestimo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "livro_id, unique = true")
    private Livro livro;

    private LocalDate dataEmprestimo;
    
    private LocalDate dataDevolucao;

    
}
