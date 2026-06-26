package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import ec.com.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRepository;

    public void guardar(Mail mail) {
        mail.persist();
    }

    public Mail buscarPorDestinatario(String destinatario) {
        return this.mailRepository.buscarPorDestinatario(destinatario);
    }

    public Mail buscarPorAsunto(String asunto) {
        return this.mailRepository.buscarPorAsunto(asunto);
    }

    public Mail buscarPorMensaje(String mensaje) {
        return this.mailRepository.buscarPorMensaje(mensaje);
    }

    public Mail buscarPorAdjunto(String adjunto) {
        return this.mailRepository.buscarPorAdjunto(adjunto);
    }
}
