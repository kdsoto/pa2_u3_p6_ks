package ec.com.uce;

import java.time.LocalDate;
import ec.com.uce.domain.model.Cliente;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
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
        EntityManager entityManager;

        @Override
        @Transactional
        public int run(String... args) throws Exception {

            Factura factura = new Factura();
            factura.setFecha(LocalDate.now());
            factura.setNombre("Factura de prueba");
            factura.setNumero("F-001");
            factura.setRuc("9999999999001");
            this.facturaRepository.persist(factura);

            for (int i = 1; i <= 500; i++) {
                Cliente cliente = new Cliente();
                cliente.setNombre("Nombre " + i);
                cliente.setApellido("Apellido " + i);
                cliente.setCorreo("cliente" + i + "@correo.com");
                cliente.setTelefono(String.format("09%08d", i));
                cliente.setDireccion("Direccion " + i);
                this.entityManager.persist(cliente);
            }

            java.util.List<Reporte> lista = new java.util.ArrayList<>();

            for (int i = 0; i < 10; i++) {
                Reporte r = new Reporte();
                r.setNombre("Reporte " + (i));
                r.setDescripcion("Descripcion " + (i ));
                r.setFecha(LocalDate.now());
                r.setEstado("Pendiente");
                r.setTipo("Tipo " + (i));
                r.setFactura(factura);
                lista.add(r);
            }
            
            this.reporteService.guardarListReportes(lista);
            return 0;
        }
    }
}
