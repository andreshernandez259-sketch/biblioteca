package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.AutorEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {
    private final AutorRepository repository;

    @Autowired
    public AutorService(AutorRepository repository) { this.repository = repository; }

    public List<AutorEntity> findAll() { return repository.findAll(); }
    public AutorEntity save(AutorEntity entity) { return repository.save(entity); }
    public Optional<AutorEntity> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
}