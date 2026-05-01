package com.example.library.config;

import com.example.library.model.Usuario;
import com.example.library.model.UsuarioRole;
import com.example.library.repository.UserRoleRepository;
import com.example.library.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            UsuarioRepository usuarioRepository,
            UserRoleRepository roleRepository,
            PasswordEncoder encoder
    ) {
        return args -> {

            UsuarioRole aluno = roleRepository.findByName("ROLE_ALUNO")
                    .orElseGet(() -> roleRepository.save(new UsuarioRole("ROLE_ALUNO")));

            UsuarioRole professor = roleRepository.findByName("ROLE_PROFESSOR")
                    .orElseGet(() -> roleRepository.save(new UsuarioRole("ROLE_PROFESSOR")));

            UsuarioRole adm = roleRepository.findByName("ROLE_ADM")
                    .orElseGet(() -> roleRepository.save(new UsuarioRole("ROLE_ADM")));

            if (usuarioRepository.findByEmail("adm@email.com").isEmpty()) {
                Usuario admin = Usuario.builder() //Sem isso não conseguiriamos utilizar os endpoints porque precisamos de um adm ksks
                        .nomeCompleto("Administrador")
                        .email("adm@email.com")
                        .senha(encoder.encode("123456"))
                        .role(adm)
                        .build();

                usuarioRepository.save(admin);
            }
        };
    }
}