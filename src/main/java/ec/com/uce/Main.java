package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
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
        private ClienteRepositoryImpl clienteRepository;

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
            this.entityManager.flush();

            java.util.List<Reporte> lista = new java.util.ArrayList<>();

            for (int i = 0; i < 10000; i++) {
                Reporte r = new Reporte();
                r.setNombre("Reporte " + (i));
                r.setDescripcion("Descripcion " + (i));
                r.setFecha(LocalDate.now());
                r.setEstado("Pendiente");
                r.setTipo("Tipo " + (i));
                r.setFactura(factura);
                lista.add(r);
            }

           //this.reporteService.guardarListReportes(lista);
           this.reporteService.guardarListReportesParalelo(lista);
            return 0;
        }
    }
}
