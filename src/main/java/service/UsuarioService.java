package service;

import model.Usuario;
import repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static model.Usuario.*;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrarNovoUsuario(String username, String nomeCompleto, String senha) {
        Usuario u = Usuario.builder()
                .username(username)
                .nomeCompleto(nomeCompleto)
                .password(passwordEncoder.encode(senha))
                .roles(defaultRoles())
                .build();
        return usuarioRepository.save(u);
    }

    private Set<String> defaultRoles() {
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");
        return roles;
    }

    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
}