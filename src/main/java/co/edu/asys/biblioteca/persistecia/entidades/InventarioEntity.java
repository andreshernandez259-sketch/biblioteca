package co.edu.asys.biblioteca.persistecia.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inventario")
@NoArgsConstructor
@Getter
@Setter
public class InventarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombres")
    private String nombres;

    @Column(name = "existencisas")
    private Integer existencias;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id-categorias")
    private CategoriaEntity categoria;
}