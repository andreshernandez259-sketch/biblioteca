package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.ExtraviadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExtraviadosRepository extends JpaRepository<ExtraviadoEntity, Long> {
}
