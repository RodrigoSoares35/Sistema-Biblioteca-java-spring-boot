
package sistema.biblioteca.emprestimos;

import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sistema.biblioteca.Exception.ResourceNotFoundException;
import sistema.biblioteca.livro.Livro;
import sistema.biblioteca.livro.LivroRepository;


@Service
@Transactional
public class EmprestimoService {
    
    @Autowired
    EmprestimoRepository emprestimoRepository;
    
    @Autowired
    LivroRepository livroRepository;
   
    public Emprestimo CriarEmprestimo(Emprestimo emprestimo){

    emprestimo.setId(null);

    Integer livroId = emprestimo.getLivro().getId();

    Livro livro = livroRepository.findById(livroId)
        .orElseThrow(() -> new RuntimeException("Livro não encontrado ☹"));

    if (!livro.isDisponivel()) {
        throw new RuntimeException("Desculpe livro indisponível para empréstimo ☹");
    }
   

    // associa o livro gerenciado ao empréstimo
    emprestimo.setLivro(livro);

    return emprestimoRepository.save(emprestimo);
}
    @Transactional       
    public Emprestimo AtualizarEmprestimo (Integer emprestimoId, Emprestimo emprestimoRequest){
      
        Emprestimo emprestimo = getEmprestimoId(emprestimoId);

        emprestimo.setDataDevolucao(emprestimoRequest.getDataDevolucao());
        
        return emprestimoRepository.save(emprestimo);

    }
      public List<Emprestimo> ListarTodosEmprestimo() {
       return emprestimoRepository.findAll();

    }
      public Emprestimo getEmprestimoId(Integer emprestimoId) {

     return emprestimoRepository.findById(emprestimoId).orElseThrow(()
     -> new ResourceNotFoundException("Emprestimo não encontrado " + emprestimoId));

    }
       public void DeletarEmprestimo(Integer emprestimoId) {

        Emprestimo emprestimo = getEmprestimoId(emprestimoId);

        emprestimoRepository.deleteById(emprestimo.getId());

    }
       
     public List<Emprestimo> BuscarPorId(Integer id) {
       return emprestimoRepository.findByLivroId(id);
    }   

    List<Emprestimo> BuscarPorUsuarioId(Integer usuario_id ) {
        return emprestimoRepository.findByUsuarioId(usuario_id);
    }
   

}
