package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import ec.com.uce.application.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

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

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte reporte = new Reporte();
        reporte.setNombre("Area de Reportes");
        reporte.setDescripcion("Reporte de Faactura");
        reporte.setFecha(LocalDate.now());
        reporte.setEstado("Pendiente");
        reporte.setTipo("Factura Prueba");
        reporte.setFactura(factura);

        ReporteServiceTarea reporteServiceTarea = new ReporteServiceTarea(reporte, this.reporteService);
        executorService.submit(reporteServiceTarea);
        

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa3@uce.edu.ec");
        mail.setMensaje("Generacion del reporte de factura");
        mail.setFactura(factura);
        MailServiceTarea mailServiceTarea = new MailServiceTarea(mail, this.mailService);
        executorService.submit(mailServiceTarea);

        // Cerrar el ExecutorService después de enviar las tareas
        executorService.shutdown();
        try{
            Thread.sleep(200000);

        }catch (Exception e){
            
        }


    }
}
