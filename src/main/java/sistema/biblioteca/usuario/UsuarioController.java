
package sistema.biblioteca.usuario;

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
public class UsuarioController {
    
    @Autowired
    UsuarioService usuarioService;
    
     @GetMapping("/cadastrar-usuario")
    public String CadastrarUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "cadastrar-usuario";
    }
    
     @GetMapping("/listar-usuario")
    public String ListaLivro(Model model) {
        model.addAttribute("listaUsuario", usuarioService.ListarTodosUsuario());
        return "lista-usuario";
    }
    
     @GetMapping("/buscar-usuario")
    public String BuscarUsuario(){
        return "buscar-usuario";
    }

    @PostMapping("/salvarUsuario")
public String SalvarUsuario(
        @Valid @ModelAttribute("usuario") Usuario usuario,
        BindingResult result,
        Model model) {

    System.out.println("Recebido: " + usuario);

    // Validação do formulário
    if (result.hasErrors()) {
        return "cadastrar-usuario";
    }

    try {
        if (usuario.getId() == null) {
            usuarioService.CriarUsuario(usuario);
            model.addAttribute("salvo", "Usuário salvo com sucesso ✅");
            return "home";
        } else {
            usuarioService.AtualizarUsuario(usuario.getId(), usuario);
            return "redirect:/listar-usuario";
        }

    } catch (DataIntegrityViolationException e) {
        // Mensagem amigável para o usuário
        model.addAttribute("erro", "Já existe um Usuário com o CPF informado ⚠️");
        return "cadastrar-usuario";
    }
}
    @GetMapping("/deletar-usuario/{id}")
        public String DeletarUsuario(@PathVariable Integer id) {
        usuarioService.DeletarUsuario(id);
        return "redirect:/listar-usuario";
}
    @GetMapping("/atualizarUsuario/{id}")
    public String atualizarUsuario(@PathVariable(value = "id") Integer id, Model model) {
        Usuario usuario  = usuarioService.getUsuarioId(id);
        model.addAttribute("usuario", usuario);
        return "atualizar-usuario";
    }
    
     @GetMapping("/pesquisar-nomeUsuario")
    public String pesquisarNomeUsuario(@RequestParam(required = false) String nome, Model model) {
        List<Usuario> resultadoNomeUsuario = new ArrayList<>();

        if (nome != null && !nome.isEmpty()) {
            resultadoNomeUsuario = usuarioService.BuscarPorNome(nome);
        }

        model.addAttribute("resultadoNomeUsuario", resultadoNomeUsuario);
        return "buscar-usuario";
    }
    
     @GetMapping("/pesquisar-CpfUsuario")
    public String pesquisarCpfUsuario(@RequestParam(required = false) String cpf, Model model) {
        List<Usuario> resultadoCpfUsuario = new ArrayList<>();

        if (cpf != null && !cpf.isEmpty()) {
            resultadoCpfUsuario = usuarioService.BuscarPorCpf(cpf);
        }

        model.addAttribute("resultadoCpfUsuario", resultadoCpfUsuario);
        return "buscar-usuario";
    }
    
}
