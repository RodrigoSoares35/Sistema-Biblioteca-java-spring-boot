
package sistema.biblioteca.login;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class SenhaCript {
    
      public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String senhaCriptografada = encoder.encode("Admin");
        System.out.println(senhaCriptografada);
        // para gerar uma senha basta executar a classe e escrever a nova senha no lugar do admin
    }
    
}
