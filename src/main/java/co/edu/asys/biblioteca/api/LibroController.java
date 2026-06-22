package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.LibroEntity;
import co.edu.asys.biblioteca.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/libro")
public class LibroController {
    private final LibroService libroService;

    @Autowired
    public LibroController(LibroService libroService) { this.libroService = libroService; }

    @GetMapping
    public ResponseEntity<List<LibroEntity>> listar() { return ResponseEntity.ok(libroService.findAll()); }

    @PostMapping
    public ResponseEntity<LibroEntity> crear(@RequestBody LibroEntity libro) { return ResponseEntity.ok(libroService.save(libro)); }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LibroEntity>> obtener(@PathVariable Long id) { return ResponseEntity.ok(libroService.findById(id)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        libroService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}