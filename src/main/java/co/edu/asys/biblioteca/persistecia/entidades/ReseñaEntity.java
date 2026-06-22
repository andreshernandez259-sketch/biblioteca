package co.edu.asys.biblioteca.persistecia.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Reseña")
@Getter
@Setter
@NoArgsConstructor
public class ReseñaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private UsuarioEntity usuario;
    @ManyToOne
    @JoinColumn(name = "id_libro")
    private LibroEntity libro;
    private int puntuacion;
}