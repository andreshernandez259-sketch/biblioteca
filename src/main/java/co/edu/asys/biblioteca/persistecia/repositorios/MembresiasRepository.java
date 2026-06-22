package co.edu.asys.biblioteca.persistecia.repositorios;

import co.edu.asys.biblioteca.persistecia.entidades.MembresiaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembresiasRepository extends JpaRepository<MembresiaEntity, Long> {
}
