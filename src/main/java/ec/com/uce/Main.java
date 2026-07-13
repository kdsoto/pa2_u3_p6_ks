package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ClienteService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Cliente;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ClienteRepositoryImpl;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements io.quarkus.runtime.QuarkusApplication {

        @Inject
        private ReporteService reporteService;

        @Inject
        private FacturaRepositoryImpl facturaRepository;

        @Inject
        private ClienteService clienteService;

        @Inject
        EntityManager entityManager;

        @Override
        @Transactional
        public int run(String... args) throws Exception {

            List<Cliente> clientes = new ArrayList<>();

            for (int i = 1; i <= 500000; i++) {

                Cliente c = new Cliente();

                c.setNombre("Cliente " + i);
                c.setApellido("Apellido " + i);
                c.setCorreo("cliente" + i + "@gmail.com");
                c.setTelefono("099" + String.format("%07d", i));
                c.setDireccion("Dirección " + i);

                clientes.add(c);
            }

            /*System.out.println("Iniciando inserción secuencial...");
            clienteService.guardarSecuencial(clientes);*/

            System.out.println("Iniciando inserción paralela...");
            clienteService.guardarParalelo(clientes);

            return 0;
        }
    }
}
