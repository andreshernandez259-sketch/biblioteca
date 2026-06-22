package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.CategoriaEntity;
import co.edu.asys.biblioteca.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {
    private final CategoriaService categoriaService;

    @Autowired
    public CategoriaController(CategoriaService categoriaService) { this.categoriaService = categoriaService; }

    @GetMapping
    public ResponseEntity<List<CategoriaEntity>> listar() { return ResponseEntity.ok(categoriaService.findAll()); }

    @PostMapping
    public ResponseEntity<CategoriaEntity> crear(@RequestBody CategoriaEntity categoria) { return ResponseEntity.ok(categoriaService.save(categoria)); }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<CategoriaEntity>> obtener(@PathVariable Long id) { return ResponseEntity.ok(categoriaService.findById(id)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}