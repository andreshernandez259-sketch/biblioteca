package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.ReseñaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReseñasRepository extends JpaRepository<ReseñaEntity, Long> {
}
