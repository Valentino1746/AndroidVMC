package mx.edu.unpa.android.service.impl;

import mx.edu.unpa.android.domain.Usuario;
import mx.edu.unpa.android.repository.UsuarioRepository;
import mx.edu.unpa.android.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    // Usamos @Autowired para mantener el mismo estilo visual que pediste en el controller
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public Iterable<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> findById(Integer id) {
        return usuarioRepository.findById(id);
    }

    @Override
    @Transactional
    public Usuario save(Usuario usuario) {
        // Mantenemos tu validación original: si el ID es nulo (es un usuario nuevo)
        // y el email ya existe, lanzamos la excepción.
        if (usuario.getId() == null && usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El email ya está registrado: " + usuario.getEmail());
        }

        return usuarioRepository.save(usuario);
    }
}