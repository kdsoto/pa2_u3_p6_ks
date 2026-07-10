package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.application.interceptor.Auditar;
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
public class FacturaService {

    // Los metodos qu encontramos es por la extencion de Panache

    @Inject
    private ReporteService reporteService;
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private MailService mailService;

    @TiempoGuardar
    public void guardarFactura(Factura factura) {
    // factura.persist();
    String nombreHilo = Thread.currentThread().getName();
    System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
    System.out.println("ID: " + Thread.currentThread().threadId());
    this.facturaRepositoryImpl.persist(factura);

    Reporte reporte = new Reporte();
    reporte.setNombre("Factura Generada");
    reporte.setDescripcion("Ya cagaste Smith");
    this.reporteService.guardar(reporte);

    Mail mail = new Mail();
    mail.setAsunto("Reporte Generado");
    mail.setDestinatario("cetelloa@uce.edu.ec");
    this.mailService.guardar(mail);

    }

   

    public Factura buscarPorId(Integer id) {
        // return Factura.findById(id);
        return this.facturaRepositoryImpl.findById(id);
    }

}