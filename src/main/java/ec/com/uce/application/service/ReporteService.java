package ec.com.uce.application.service;

import ec.com.uce.application.interceptor.TiempoGuardar;
import java.time.LocalDate;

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

    @TiempoGuardar
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.reporteRepository.persist(reporte);
    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepository.findById(id);
    }

    public void eliminar(Reporte reporte) {
        this.reporteRepository.delete(reporte);
    }

    public void actualizar(Reporte reporte) {
        this.reporteRepository.persist(reporte);
    }

    public Reporte buscarPorNombre(String nombre) {
        return this.reporteRepository.buscarPorNombre(nombre);
    }

    public Reporte buscarPorDescripcion(String descripcion) {
        return this.reporteRepository.buscarPorDescripcion(descripcion);
    }

    public Reporte buscarPorFecha(LocalDate fecha) {
        return this.reporteRepository.buscarPorFecha(fecha);
    }

    public Reporte buscarPorEstado(String estado) {
        return this.reporteRepository.buscarPorEstado(estado);
    }

    public Reporte buscarPorTipo(String tipo) {
        return this.reporteRepository.buscarPorTipo(tipo);
    }

}
