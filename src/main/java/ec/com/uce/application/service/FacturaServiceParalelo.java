package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import ec.com.uce.application.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepository;

    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    @Inject
    private MailServiceTarea mailServiceTarea;

    @TiempoGuardar
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepository.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte reporte = new Reporte();
        reporte.setNombre("Area de Reportes");
        reporte.setDescripcion("Reporte de Factura Ahora6");
        reporte.setFecha(LocalDate.now());
        reporte.setEstado("Pendiente");
        reporte.setTipo("Factura Prueba");
        reporte.setFactura(factura);

        this.reporteServiceTarea.setReporte(reporte);

        //ReporteServiceTarea reporteServiceTarea = new ReporteServiceTarea(reporte);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);
        

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa36@uce.edu.ec");
        mail.setMensaje("Generacion del reporte de factura");
        mail.setFactura(factura);

        this.mailServiceTarea.setMail(mail);

        //MailServiceTarea mailServiceTarea = new MailServiceTarea(mail);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);

        // Esperar a que ambas tareas se completen antes de continuar
        reporteFuture.get();
        mailFuture.get();

        // Cerrar el ExecutorService después de enviar las tareas
        executorService.shutdown();
        
    }
}