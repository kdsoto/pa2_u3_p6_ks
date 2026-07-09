package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Auditoria auditoria) {
        em.persist(auditoria);
    }

    @Override
    public void actualizar(Auditoria auditoria) {
        em.merge(auditoria);
    }

    @Override
    public void eliminar(Integer id) {
        Auditoria auditoria = em.find(Auditoria.class, id);
        if (auditoria != null) {
            em.remove(auditoria);
        }
    }
}