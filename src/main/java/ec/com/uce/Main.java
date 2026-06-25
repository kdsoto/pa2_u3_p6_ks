package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.domain.model.Factura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
    Quarkus.run(App.class, args);
    }

    public static class App implements io.quarkus.runtime.QuarkusApplication {
        
        @Inject
        private FacturaService facturaService;
        
        @Override
        public int run(String... args) throws Exception {
                System.out.println("Prueba de ejecución de la aplicación Quarkus");
                
                Factura fact1 = new Factura();
                fact1.setNombre("Factura de prueba");
                fact1.setFecha(LocalDate.now());
                fact1.setNumero("001-001-0000000001");
                fact1.setRuc("1234567890");

                Factura fact2 = new Factura();
                fact2.setNombre("Factura de prueba 2");
                fact2.setFecha(LocalDate.now());
                fact2.setNumero("001-001-0000000002");
                fact2.setRuc("0987654321");

                //this.facturaService.guardar(fact2);

                //this.facturaService.guardar(fact1);
                Factura factImp =this.facturaService.buscarPorId(1);

                System.out.println("Factura " + factImp.getNumero() + "\n" + factImp.toString());



                return 0;
        }
    }
}
