package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.VentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaReository extends JpaRepository<VentaEntity, Long> {
}
