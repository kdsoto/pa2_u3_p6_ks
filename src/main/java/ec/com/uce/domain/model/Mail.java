package ec.com.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
@Table(name = "mail")
public class Mail extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_mail_generador", sequenceName = "seq_mail", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_mail_generador")
    @Column(name = "mail_id")
    private Integer id;

    @Column(name = "mail_destinatario")
    private String destinatario;

    @Column(name = "mail_asunto")
    private String asunto;

    @Column(name = "mail_mensaje")
    private String mensaje;

    @Column(name = "mail_adjunto")
    private String adjunto;

    @Column(name = "mail_estado")
    private String estado;

    @ManyToOne
    @JoinColumn(name = "fact_id")
    private Factura factura;
}
