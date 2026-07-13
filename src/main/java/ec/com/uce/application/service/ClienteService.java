package ec.com.uce.application.service;


import java.util.List;

import ec.com.uce.application.interceptor.Auditar;
import ec.com.uce.domain.model.Cliente;
import ec.com.uce.infraestructure.repository.ClienteRepositoryImpl;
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

    // Secuencial
    @Auditar
    public void guardarSecuencial(List<Cliente> clientes) {

        long inicio = System.currentTimeMillis();

        clientes.forEach(clienteRepository::persist);

        long fin = System.currentTimeMillis();

        System.out.println("--------------------------------");
        System.out.println("Tiempo Secuencial: " + (fin - inicio) + " ms");
    }

    // Paralelo (Fork-Join)
    @Auditar
    public void guardarParalelo(List<Cliente> clientes) {

        long inicio = System.currentTimeMillis();

        clientes.parallelStream().forEach(clienteRepository::persist);

        long fin = System.currentTimeMillis();

        System.out.println("--------------------------------");
        System.out.println("Tiempo Paralelo: " + (fin - inicio) + " ms");
    }

}