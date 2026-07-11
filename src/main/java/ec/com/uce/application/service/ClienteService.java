package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Cliente;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ClienteRepositoryImpl;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.persist(cliente);
    }

    public Cliente buscarPorId(Integer id) {
        return this.clienteRepository.findById(id);
    }

    public List<Cliente> listar() {
        return this.clienteRepository.listAll();
    }

    public void guardarListClientes(List<Cliente> clientes) {
        this.clienteRepository.guardarListClientes(clientes);
    }

}