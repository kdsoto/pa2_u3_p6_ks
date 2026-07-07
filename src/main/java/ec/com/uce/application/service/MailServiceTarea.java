package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class MailServiceTarea implements Runnable {

    @Inject
    private MailService mailService;

    private Mail mail;

    public void setMail(Mail mail) {
        this.mail = mail;
    }

    
    @Override
    public void run() {
        System.out.println("Nombre del hilo MailServiceTarea: " + Thread.currentThread().getName());
        this.mailService.guardar(this.mail);
        System.out.println("Terminada la ejecución de MailServiceTarea");
    }

}
