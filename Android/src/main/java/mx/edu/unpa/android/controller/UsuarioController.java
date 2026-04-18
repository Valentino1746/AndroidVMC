package mx.edu.unpa.android.controller;

import mx.edu.unpa.android.domain.Usuario;
import mx.edu.unpa.android.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedList;
import java.util.Optional;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping(path = "/app")
    public Iterable<Usuario> index() {
        Iterable<Usuario> usuarios = usuarioService.findAll();
        return usuarioService.findAll();
    }

    @PostMapping(path = "/fnd")
    public ResponseEntity<?> read(@RequestParam("id") Integer id) {
        Optional<Usuario> oUsuario = usuarioService.findById(id);

        if(oUsuario.isPresent()) {
            LinkedList<Usuario> usuarioList = new LinkedList<>();
            usuarioList.add(oUsuario.get());
            return ResponseEntity.ok(usuarioList);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Usuario> create(@RequestBody Usuario usuario) {
        Usuario saveUsuario = usuarioService.save(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(saveUsuario);
    }
}