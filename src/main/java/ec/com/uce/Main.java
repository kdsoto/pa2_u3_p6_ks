package ec.com.uce;

import java.time.LocalDate;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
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
        private MailService mailService;

        @Inject
        private FacturaService facturaService;

        @Inject
        private ReporteService reporteService;
        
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

                facturaService.guardar(fact1);
                facturaService.guardar(fact2);
                
                //crear Mail
                Mail mail1 = new Mail();
                mail1.setDestinatario("destinatario1@example.com");
                mail1.setAsunto("Asunto de la prueba");
                mail1.setMensaje("Mensaje de la prueba");
                mail1.setAdjunto("adjunto1.pdf");
                mail1.setFactura(fact1);

                Mail mail2 = new Mail();
                mail2.setDestinatario("destinatario2@example.com");
                mail2.setAsunto("Asunto de la prueba 2");
                mail2.setMensaje("Mensaje de la prueba 2");
                mail2.setAdjunto("adjunto2.pdf");
                mail2.setFactura(fact1);

                Mail mail3 = new Mail();
                mail3.setDestinatario("destinatario1@example.com");
                mail3.setAsunto("Asunto de la prueba 3");
                mail3.setMensaje("Mensaje de la prueba 3");
                mail3.setAdjunto("adjunto3.pdf");
                mail3.setFactura(fact2);

                //mailService.guardar(mail1);
                //mailService.guardar(mail2);
                //mailService.guardar(mail3);

                Reporte rep1 = new Reporte();
                rep1.setNombre("Reporte de prueba");
                rep1.setNombre("Supervisor de ventas");
                rep1.setDescripcion("Descripción del reporte de prueba");
                rep1.setEstado("Activo");
                rep1.setTipo("URGENTE");
                rep1.setFecha(LocalDate.now());
                rep1.setFactura(fact1);

                Reporte rep2 = new Reporte();
                rep2.setNombre("Reporte de prueba 2");
                rep2.setNombre("Supervisor de compras");
                rep2.setDescripcion("Descripción del reporte de prueba 2");
                rep2.setEstado("Inactivo");
                rep2.setTipo("NORMAL");
                rep2.setFecha(LocalDate.now());
                rep2.setFactura(fact2);

                //reporteService.guardar(rep1);
                reporteService.guardar(rep2);

                System.out.println("**********************");
                Mail mailEncontrado = mailService.buscarPorDestinatario("destinatario1@example.com");
                System.out.println("Mail encontrado por destinatario: " + mailEncontrado);

                System.out.println("**********************");
                Reporte reporteEncontrado = reporteService.buscarPorNombre("Reporte de prueba");
                System.out.println("Reporte encontrado por nombre: " + reporteEncontrado);

                return 0;
        }
    }
}
