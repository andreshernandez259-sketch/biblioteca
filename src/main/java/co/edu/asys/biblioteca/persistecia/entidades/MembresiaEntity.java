package co.edu.asys.biblioteca.persistecia.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Membresias")
@NoArgsConstructor
@Getter
@Setter
public class MembresiaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo")
    private String tipo;

    @Column(name = "limite_libros")
    private Integer limiteLibros;

    @Column(name = "dias_prestamo")
    private Integer diasPrestamo;
}