package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.AutorEntity;
import co.edu.asys.biblioteca.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/autor")
public class AutorController {
    private final AutorService autorService;

    @Autowired
    public AutorController(AutorService autorService) { this.autorService = autorService; }

    @GetMapping
    public ResponseEntity<List<AutorEntity>> listar() { return ResponseEntity.ok(autorService.findAll()); }

    @PostMapping
    public ResponseEntity<AutorEntity> crear(@RequestBody AutorEntity autor) { return ResponseEntity.ok(autorService.save(autor)); }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<AutorEntity>> obtener(@PathVariable Long id) { return ResponseEntity.ok(autorService.findById(id)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        autorService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}