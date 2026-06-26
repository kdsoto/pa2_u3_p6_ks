package ec.com.uce.infraestructure.repository;

import java.time.LocalDate;

import ec.com.uce.domain.model.Reporte;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteRepositoryImpl implements PanacheRepositoryBase<Reporte, Integer> {

    @Inject
    private EntityManager em;

    public Reporte buscarPorNombre(String nombre){
        return em.createQuery(
                "SELECT r FROM Reporte r WHERE r.nombre = :nombre",
                Reporte.class)
                .setParameter("nombre", nombre)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Reporte buscarPorDescripcion(String descripcion){
        return em.createQuery(
                "SELECT r FROM Reporte r WHERE r.descripcion = :descripcion",
                Reporte.class)
                .setParameter("descripcion", descripcion)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Reporte buscarPorFecha(LocalDate fecha){
        return em.createQuery(
                "SELECT r FROM Reporte r WHERE r.fecha = :fecha",
                Reporte.class)
                .setParameter("fecha", fecha)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Reporte buscarPorEstado(String estado){
        return em.createQuery(
                "SELECT r FROM Reporte r WHERE r.estado = :estado",
                Reporte.class)
                .setParameter("estado", estado)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Reporte buscarPorTipo(String tipo){
        return em.createQuery(
                "SELECT r FROM Reporte r WHERE r.tipo = :tipo",
                Reporte.class)
                .setParameter("tipo", tipo)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

}
