package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

import ec.com.uce.application.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepository;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @TiempoGuardar
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.facturaRepository.persist(factura);

        Reporte reporte = new Reporte();
        reporte.setNombre("Area de Reportes");
        reporte.setDescripcion("Reporte de Factura Ahora 7");
        reporte.setFecha(LocalDate.now());
        reporte.setEstado("Pendiente");
        reporte.setTipo("Factura Prueba");
        reporte.setFactura(factura);

        CompletableFuture<Void> completableReporte = CompletableFuture.runAsync(() -> {
            this.reporteService.guardar(reporte);
        });

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa37@uce.edu.ec");
        mail.setMensaje("Generacion del reporte de factura");
        mail.setFactura(factura);

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> {
            this.mailService.guardar(mail);
        });

        CompletableFuture.allOf(completableReporte, completableMail).join();

    }

}
