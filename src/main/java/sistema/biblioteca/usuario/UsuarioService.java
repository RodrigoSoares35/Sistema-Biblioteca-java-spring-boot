
package sistema.biblioteca.usuario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sistema.biblioteca.Exception.ResourceNotFoundException;

@Service
public class UsuarioService {
    
    @Autowired
    UsuarioRepository usuarioRepository;
    
    public Usuario CriarUsuario(Usuario usuario){
        usuario.setId(null);
        return usuarioRepository.save(usuario);
       
    }
            
    public Usuario AtualizarUsuario (Integer usuarioId, Usuario usuarioRequest){
      
        Usuario usuario = getUsuarioId(usuarioId);

        usuario.setNome(usuarioRequest.getNome());

        usuario.setCpf(usuarioRequest.getCpf());

        usuario.setTelefone(usuarioRequest.getTelefone());
        
        usuario.setEndereco(usuarioRequest.getEndereco());
        
        return usuarioRepository.save(usuario);

    }
      public List<Usuario> ListarTodosUsuario() {
       return usuarioRepository.findAll();

    }
      public Usuario getUsuarioId(Integer usuarioId) {

     return usuarioRepository.findById(usuarioId).orElseThrow(()
     -> new ResourceNotFoundException("Usuario não encontrado " + usuarioId));

    }
       public void DeletarUsuario(Integer usuarioId) {

        Usuario usuario = getUsuarioId(usuarioId);

        usuarioRepository.deleteById(usuario.getId());

    }
    
     public List<Usuario> BuscarPorNome(String nome) {
       return usuarioRepository.findByNomeContaining(nome);
    }
     
     public List<Usuario> BuscarPorCpf(String cpf) {
       return usuarioRepository.findByCpfContaining(cpf);
    }


}
