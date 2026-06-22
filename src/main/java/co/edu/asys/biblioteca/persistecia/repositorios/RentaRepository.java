package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.RentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentaRepository extends JpaRepository<RentaEntity, Long> {
}
