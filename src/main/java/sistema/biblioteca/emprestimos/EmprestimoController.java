
package sistema.biblioteca.emprestimos;

import org.springframework.stereotype.Controller;


@Controller
public class EmprestimoController {
    
//    @PostMapping("/salvarEmprestimo")
//public String salvarEmprestimo(
//        @ModelAttribute("e") Emprestimo e,
//        RedirectAttributes redirect) {
//
//    try {
//        e.setDataEmprestimo(LocalDate.now());
//        emprestimoRepository.save(e);
//
//        redirect.addFlashAttribute("salvo", "Empréstimo realizado com sucesso 📚");
//        return "redirect:/cadastrar-emprestimo";
//
//    } catch (DataIntegrityViolationException ex) {
//
//        redirect.addFlashAttribute(
//            "erro",
//            "Este livro já está em uso no momento ❌"
//        );
//        return "redirect:/cadastrar-emprestimo";
//    }
//}
}
