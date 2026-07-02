package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.inject.Inject;


public class MailServiceTarea implements Runnable {

    //@Inject
    private MailService mailService;

    private Mail mail;

    public MailServiceTarea(Mail mail, MailService mailService) {
        this.mail = mail;
        this.mailService = mailService;
    }

    
    @Override
    public void run() {
        System.out.println("Nombre del hilo MailServiceTarea: " + Thread.currentThread().getName());
        this.mailService.guardar(this.mail);
    }

}
