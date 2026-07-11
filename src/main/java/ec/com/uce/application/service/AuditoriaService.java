package ec.com.uce.application.service;

import ec.com.uce.domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    @Inject
    private ec.com.uce.infraestructure.repository.AuditoriaRepository auditoriaRepository;

    @Transactional
    public void insertar(Auditoria auditoria){
        this.auditoriaRepository.insertar(auditoria);
    }

}
