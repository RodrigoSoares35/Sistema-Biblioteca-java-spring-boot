
package sistema.biblioteca.emprestimos;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDate;
import sistema.biblioteca.livro.Livro;
import sistema.biblioteca.usuario.Usuario;

@Data
@Entity
@Table(name="emprestimo")
public class Emprestimo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
  
    @ManyToOne
    @JoinColumn(name = "livro_id")
    private Livro livro;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private LocalDate dataEmprestimo;
    
    private LocalDate dataDevolucao;

     @PrePersist
    public void prePersist() {
        this.dataEmprestimo = LocalDate.now(); // Data atual no momento do insert , unique = true
    }
}
