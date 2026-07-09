package ec.com.uce.application.service;

import ec.com.uce.application.interceptor.Auditar;
import java.time.LocalDate;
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

    @Auditar
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(3000); // Simula un retraso de 2 segundos
        } catch (Exception e) {
        }
        this.reporteRepository.persist(reporte);
    }

    @Auditar
    public void guardarListReportes(List<Reporte> reportes) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(3000); // Simula un retraso de 2 segundos
        } catch (Exception e) {
        }
        this.reporteRepository.persist(reportes);
    }

}
