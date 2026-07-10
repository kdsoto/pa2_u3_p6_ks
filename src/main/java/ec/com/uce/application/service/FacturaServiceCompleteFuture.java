package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import ec.com.uce.application.interceptor.Auditar;
import ec.com.uce.application.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FacturaServiceCompleteFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @TiempoGuardar
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        //////////////////////////

        Reporte reporte = new Reporte();
        reporte.setDescripcion("Reporte de Factura");
        reporte.setFactura(factura);
        CompletableFuture<Void> completableReporte = CompletableFuture
                .runAsync(() -> this.reporteService.guardar(reporte));

        ///////////////////////////

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa:3@uce.edu.ec");
        mail.setMensaje("Generacion del reporte de factura");
        mail.setFactura(factura);

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> this.mailService.guardar(mail));

        // Espera hasta que las dos tareas/hilos de terminen
        CompletableFuture.allOf(completableReporte, completableMail).join();
    }

}