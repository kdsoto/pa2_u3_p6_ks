package ec.com.uce.domain.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@ToString
@Entity
@Table(name = "factura")
public class Factura extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_factura_generador", sequenceName = "seq_factura", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_factura_generador")
    @Column(name = "fact_id")
    private Integer id;

    @Column(name = "fact_fecha")
    private LocalDate fecha;

    @Column(name = "fact_nombre")
    private String nombre;

    @Column(name = "fact_numero")
    private String numero;

    @Column(name = "fact_ruc")
    private String ruc;
}
