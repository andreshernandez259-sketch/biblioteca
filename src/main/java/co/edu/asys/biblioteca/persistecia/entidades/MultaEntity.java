package co.edu.asys.biblioteca.persistecia.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "multas")
@NoArgsConstructor
@Getter
@Setter
public class MultaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id-renta")
    private RentaEntity renta;

    @Column(name = "monto")
    private Double monto;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha-pagar")
    private LocalDate fechaPagar;
}