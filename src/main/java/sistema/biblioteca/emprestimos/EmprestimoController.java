
package sistema.biblioteca.emprestimos;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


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

    } catch (DataIntegrityViolationException e) {
        // Mensagem amigável para o usuário
        model.addAttribute("erro", "Já existe um Emprestimo com o ID do livro informado ⚠️");
        return "cadastrar-emprestimo";
    }
   }
//    @PostMapping("/salvarEmprestimo")
//    public String SalvarEmprestimo(
//        @Valid @ModelAttribute("emprestimo") Emprestimo emprestimo,
//        BindingResult result,
//        Model model) {
//
//    System.out.println("Recebido: " + emprestimo);
//
//    if (result.hasErrors()) {
//        return "cadastrar-emprestimo";
//    }
//    
//    try {
//        // SEMPRE criar novo empréstimo (histórico)
//        emprestimoService.CriarEmprestimo(emprestimo);
//
//        model.addAttribute("salvo", "Empréstimo registrado com sucesso ✅");
//        return "home";
//
//    } catch (RuntimeException e) {
//        // erro de regra de negócio (livro indisponível)
//        model.addAttribute("erro", e.getMessage());
//        return "cadastrar-emprestimo";
//    }
//}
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

}
