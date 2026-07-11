package ec.com.uce.application.service;

import ec.com.uce.application.interceptor.Auditar;
import java.util.List;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepository;

    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.reporteRepository.persist(reporte);
    }

    public void guardarListReportesParalelo(List<Reporte> reportes) {
        this.guardarListReportes(reportes);
    }

    @Auditar
    public void guardarListReportes(List<Reporte> reportes) {
        for (Reporte reporte : reportes) {
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());
            this.reporteRepository.persist(reporte);
        }
    }

}
