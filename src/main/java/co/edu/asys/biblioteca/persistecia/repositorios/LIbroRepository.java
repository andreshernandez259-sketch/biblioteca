package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.LibroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LIbroRepository extends JpaRepository<LibroEntity, Long> {
}
