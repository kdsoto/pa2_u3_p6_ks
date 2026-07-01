package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.application.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepositoryImpl facturaRepository;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @TiempoGuardar
    public void guardar(Factura factura) {

        // factura.persist();
        this.facturaRepository.persist(factura);
        // factura.persist();
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepository.persist(factura);

        Reporte reporte = new Reporte();
        reporte.setFactura(factura);

        this.reporteService.guardar(reporte);

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa@uce.edu.ec");
        mail.setFactura(factura);
        this.mailService.guardar(mail);

    }

    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
        // return this.facturaRepository.findById(id);
    }

}
