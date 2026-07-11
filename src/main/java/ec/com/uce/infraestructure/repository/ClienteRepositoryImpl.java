package ec.com.uce.infraestructure.repository;

import java.util.List;

import ec.com.uce.domain.model.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements PanacheRepositoryBase<Cliente, Integer> {

    public void guardarListClientes(List<Cliente> clientes) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ClienteRepositoryImpl: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }
        this.persist(clientes);
    }

}