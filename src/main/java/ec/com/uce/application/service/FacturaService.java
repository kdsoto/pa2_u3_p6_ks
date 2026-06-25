package ec.com.uce.application.service;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepositoryImpl facturaRepository;

    public void guardar(Factura factura) {
        
        factura.persist();
        //this.facturaRepository.persist(factura);
    }

    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
        //return this.facturaRepository.findById(id);
    }


}
