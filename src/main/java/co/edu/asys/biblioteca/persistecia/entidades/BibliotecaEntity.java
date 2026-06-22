package co.edu.asys.biblioteca.persistecia.entidades;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "biblioteca")
@NoArgsConstructor
@Getter
@Setter
public class BibliotecaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ciudad")
    private CiudadEntity ciudad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_emplados")
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuarios")
    private UsuarioEntity usuario;
}