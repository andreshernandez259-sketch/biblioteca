package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.TurnoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TurnosRepository extends JpaRepository<TurnoEntity, Long> {
}
