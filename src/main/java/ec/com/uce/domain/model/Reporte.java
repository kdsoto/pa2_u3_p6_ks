package ec.com.uce.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
@Table(name = "reporte")
public class Reporte {

    @Id
    @SequenceGenerator(name = "seq_factura_generador", sequenceName = "seq_factura", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_factura_generador")
    @Column(name = "fact_id")
    private Integer id;
}
