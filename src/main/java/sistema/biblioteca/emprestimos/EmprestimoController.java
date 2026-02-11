
package sistema.biblioteca.emprestimos;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class EmprestimoController {
    
    @Autowired
    EmprestimoService emprestimoService;
    
     @GetMapping("/cadastrar-emprestimo")
     public String CadastrarEmprestimo(Model model) {
        model.addAttribute("emprestimo", new Emprestimo());
        return "cadastrar-emprestimo";
    }
    
     @GetMapping("/listar-emprestimo")
    public String ListaEmprestimo(Model model) {
        model.addAttribute("listaEmprestimo", emprestimoService.ListarTodosEmprestimo());
        return "lista-emprestimo";
    }
    
     @GetMapping("/buscar-emprestimo")
    public String BuscarEmprestimo(){
        return "buscar-emprestimo";
    }

    @PostMapping("/salvarEmprestimo")
    public String SalvarEmprestimo(
        @Valid @ModelAttribute("emprestimo") Emprestimo emprestimo,
        BindingResult result,
        Model model) {

    System.out.println("Recebido: " + emprestimo);

    // Validação do formulário
    if (result.hasErrors()) {
        return "cadastrar-emprestimo";
    }

    try {
        if (emprestimo.getId() == null) {
            emprestimoService.CriarEmprestimo(emprestimo);
            model.addAttribute("salvo", "Emprestimo salvo com sucesso ✅");
            return "home";
        } else {
            emprestimoService.AtualizarEmprestimo(emprestimo.getId(), emprestimo);
            return "redirect:/listar-emprestimo";
        }

    } catch (RuntimeException e) {
        // Mensagem amigável para o usuário
        model.addAttribute("erro", "Já existe um Emprestimo com o ID do livro informado ⚠️");
        return "cadastrar-emprestimo";
    }
   }

    @GetMapping("/deletar-emprestimo/{id}")
        public String DeletarEmprestimo(@PathVariable Integer id) {
        emprestimoService.DeletarEmprestimo(id);
        return "redirect:/listar-emprestimo";
}
    @GetMapping("/atualizarEmprestimo/{id}")
    public String atualizarEmprestimo(@PathVariable(value = "id") Integer id, Model model) {
        Emprestimo emprestimo  = emprestimoService.getEmprestimoId(id);
        model.addAttribute("emprestimo", emprestimo);
        return "atualizar-emprestimo";
    }
    
    @GetMapping("/pesquisar-livroId")
    public String pesquisarLivroId(@RequestParam(required = false) Integer livro_id, Model model) {
        
        List<Emprestimo> resultadoLivroId = new ArrayList<>();
        
         System.out.println("Livro ID recebido: " + livro_id);

        if (livro_id != null) {
            resultadoLivroId = emprestimoService.BuscarPorId(livro_id);
        }

        model.addAttribute("resultadoLivroId", resultadoLivroId);
        return "buscar-Emprestimo";
    }
    
    @GetMapping("/pesquisar-usuarioId")
    public String pesquisarUsuarioId(@RequestParam(required = false) Integer usuario_id, Model model) {
        
        List<Emprestimo> resultadoUsuarioId = new ArrayList<>();
        
         System.out.println("Usuario ID recebido: " + usuario_id);

        if (usuario_id != null) {
            resultadoUsuarioId = emprestimoService.BuscarPorUsuarioId(usuario_id);
        }

        model.addAttribute("resultadoUsuarioId", resultadoUsuarioId);
        return "buscar-Emprestimo";
    }

}
