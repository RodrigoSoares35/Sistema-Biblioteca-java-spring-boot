
package sistema.biblioteca.livro;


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
public class LivroController {
    
    @Autowired
    LivroService livroService;
    
     @GetMapping("/cadastrar-livro")
    public String CadastrarLivro(Model model) {
        model.addAttribute("livro", new Livro());
        return "cadastrar-livro";
    }
    
     @GetMapping("/listar-livro")
    public String listaLivro(Model model) {
        model.addAttribute("listaLivro", livroService.listarTodosLivro());
        return "lista-livro";
    }
    
     @GetMapping("/buscar-livro")
    public String buscarLivro(){
        return "buscar-livro";
    }

    @PostMapping("/salvarLivro")
public String salvarLivro(
        @Valid @ModelAttribute("livro") Livro livro,
        BindingResult result,
        Model model) {

    System.out.println("Recebido: " + livro);

    // Validação do formulário
    if (result.hasErrors()) {
        return "cadastrar-livro";
    }

    try {
        if (livro.getId() == null) {
            livroService.criarLivro(livro);
            model.addAttribute("salvo", "Livro salvo com sucesso ✅");
            return "home";
        } else {
            livroService.atualizarLivro(livro.getId(), livro);
            return "redirect:/listar-livro";
        }

    } catch (DataIntegrityViolationException e) {
        // Mensagem amigável para o usuário
        model.addAttribute("erro", "Já existe um  com o CGC/MF informado ⚠️.");
        return "cadastrar-livro";
    }
}
    @GetMapping("/deletar-livro/{id}")
        public String deletarLivro(@PathVariable Integer id) {
        livroService.deletarLivro(id);
        return "redirect:/listar-livro";
}
    @GetMapping("/atualizarLivro/{id}")
    public String atualizarLivro(@PathVariable(value = "id") Integer id, Model model) {
        Livro livro  = livroService.getLivroId(id);
        model.addAttribute("livro", livro);
        return "atualizar-livro";
    }
    
    @GetMapping("/pesquisar-livro")
    public String pesquisarLivro(@RequestParam(required = false) String nomeLivro, Model model) {
        List<Livro> resultadoLivro = new ArrayList<>();

        if (nomeLivro != null && !nomeLivro.isEmpty()) {
            resultadoLivro = livroService.buscarPorLivro(nomeLivro);
        }

        model.addAttribute("resultadoLivro", resultadoLivro);
        return "buscar-livro";
    }
    
    @GetMapping("/pesquisar-autor")
    public String pesquisarAutor(@RequestParam(required = false) String autor, Model model) {
        List<Livro> resultadoAutor = new ArrayList<>();

        if (autor != null && !autor.isEmpty()) {
            resultadoAutor = livroService.buscarPorAutor(autor);
        }

        model.addAttribute("resultadoAutor", resultadoAutor);
        return "buscar-livro";
    }
    
    @GetMapping("/pesquisar-categoria")
    public String pesquisarCategoria(@RequestParam(required = false) String categoria, Model model) {
        List<Livro> resultadoCategoria = new ArrayList<>();

        if (categoria != null && !categoria.isEmpty()) {
            resultadoCategoria = livroService.buscarPorCategoria(categoria);
        }

        model.addAttribute("resultadoCategoria", resultadoCategoria);
        return "buscar-livro";
    }
}
