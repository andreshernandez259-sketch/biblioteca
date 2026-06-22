package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.EmpleadoEntity;
import co.edu.asys.biblioteca.services.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/empleado")
public class EmpleadoController {
    private final EmpleadoService empleadoService;

    @Autowired
    public EmpleadoController(EmpleadoService empleadoService) { this.empleadoService = empleadoService; }

    @GetMapping
    public ResponseEntity<List<EmpleadoEntity>> listar() { return ResponseEntity.ok(empleadoService.findAll()); }

    @PostMapping
    public ResponseEntity<EmpleadoEntity> crear(@RequestBody EmpleadoEntity empleado) { return ResponseEntity.ok(empleadoService.save(empleado)); }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<EmpleadoEntity>> obtener(@PathVariable Long id) { return ResponseEntity.ok(empleadoService.findById(id)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        empleadoService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}