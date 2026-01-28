
package sistema.biblioteca.login;

import java.util.Collections;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdministradorService implements UserDetailsService{
    
     private final AdministradorRepository administradorRepository;
    
     @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Administrador  adm = administradorRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return new User(
                adm.getUsername(),
                adm.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + adm.getRole()))
        );
    }
    
    
}
