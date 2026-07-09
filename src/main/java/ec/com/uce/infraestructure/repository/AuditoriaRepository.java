package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Auditoria;

public interface AuditoriaRepository {
    void insertar(Auditoria auditoria);
    void actualizar(Auditoria auditoria);
    void eliminar(Integer id);

}
