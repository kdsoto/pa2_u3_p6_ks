package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Mail;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailRepositoryImpl implements PanacheRepositoryBase<Mail, Integer> {

    @Inject
    private EntityManager em;

    public Mail buscarPorDestinatario(String destinatario){
        return em.createQuery(
                "SELECT m FROM Mail m WHERE m.destinatario = :destinatario",
                Mail.class)
                .setParameter("destinatario", destinatario)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Mail buscarPorAsunto(String asunto){
        return em.createQuery(
                "SELECT m FROM Mail m WHERE m.asunto = :asunto",
                Mail.class)
                .setParameter("asunto", asunto)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Mail buscarPorMensaje(String mensaje){
        return em.createQuery(
                "SELECT m FROM Mail m WHERE m.mensaje = :mensaje",
                Mail.class)
                .setParameter("mensaje", mensaje)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Mail buscarPorAdjunto(String adjunto){
        return em.createQuery(
                "SELECT m FROM Mail m WHERE m.adjunto = :adjunto",
                Mail.class)
                .setParameter("adjunto", adjunto)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

}
