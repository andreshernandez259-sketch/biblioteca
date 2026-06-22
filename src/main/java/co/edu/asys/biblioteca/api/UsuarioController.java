package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.UsuarioEntity;
import co.edu.asys.biblioteca.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) { this.usuarioService = usuarioService; }

    @GetMapping
    public ResponseEntity<List<UsuarioEntity>> listar() { return ResponseEntity.ok(usuarioService.findAll()); }

    @PostMapping
    public ResponseEntity<UsuarioEntity> crear(@RequestBody UsuarioEntity usuario) { return ResponseEntity.ok(usuarioService.save(usuario)); }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<UsuarioEntity>> obtener(@PathVariable Long id) { return ResponseEntity.ok(usuarioService.findById(id)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}