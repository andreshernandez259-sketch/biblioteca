package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.CiudadEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuidadRepository extends JpaRepository<CiudadEntity, Long> {
}
