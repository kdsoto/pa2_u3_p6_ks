package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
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
        private FacturaServiceCompletableFuture facturaServiceCompletableFuture;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo principal: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());
            
            Factura factura = new Factura();
            factura.setFecha(LocalDate.now());
            factura.setNumero("001-001-00000164");
            factura.setRuc("2545828880118");
            this.facturaServiceCompletableFuture.guardar(factura);

            return 0;
        }
    }
}
