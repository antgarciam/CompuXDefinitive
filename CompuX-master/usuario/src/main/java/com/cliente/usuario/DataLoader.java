package com.cliente.usuario;

    import org.springframework.boot.CommandLineRunner;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;

import com.cliente.usuario.model.Usuario;
import com.cliente.usuario.repository.UsuarioRepository;

    @Configuration
    public class DataLoader {
        @Bean
        CommandLineRunner init(UsuarioRepository repository){
            return args -> {
                if(repository.count() == 0 ){
                    repository.save(new Usuario(null, "usuario", "prueba", "usuarioprueba@gmail.com"));
                }
            };
        }

    }
