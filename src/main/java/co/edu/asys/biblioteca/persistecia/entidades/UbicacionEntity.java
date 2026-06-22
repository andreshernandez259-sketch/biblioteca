package co.edu.asys.biblioteca.persistecia.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ubicacion")
@NoArgsConstructor
@Getter
@Setter
public class UbicacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "piso")
    private String piso;

    @Column(name = "pasillo")
    private String pasillo;

    @Column(name = "estanteria")
    private String estanteria;
}