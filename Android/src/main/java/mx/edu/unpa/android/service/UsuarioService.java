package mx.edu.unpa.android.service;

import mx.edu.unpa.android.domain.Usuario;
import java.util.Optional;

public interface UsuarioService {

    Iterable<Usuario> findAll();

    Optional<Usuario> findById(Integer id);

    Usuario save(Usuario usuario);

}