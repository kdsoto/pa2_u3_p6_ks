package ec.com.uce.domain.model;
import java.time.LocalDateTime;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "auditoria")
public class Auditoria {
    @Id
    @Column(name = "audi_id")
    @SequenceGenerator(name = "seq_auditoria_generator", sequenceName = "seq_auditoria", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_auditoria_generator")
    private Integer id;
 
    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;
 
    @Column(name = "audi_argumentos", length = 255)
    private String argumentos;
 
    @Column(name = "audi_fecha_hora_ejecucion")
    private LocalDateTime fechaHoraEjecucion;
 
    @Column(name = "audi_tiempo_ejecucion")
    private Long tiempoEjecucionMs;
 
}
