package ec.com.uce.application.service;

import ec.com.uce.application.interceptor.TiempoGuardar;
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

    @TiempoGuardar
    public void guardar(Mail mail) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo MailService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.mailRepository.persist(mail);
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
