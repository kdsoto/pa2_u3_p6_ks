package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ReporteServiceTarea implements Runnable {

    @Inject
    private ReporteService reporteService;

    private Reporte reporte;

    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }
    
    @Override
    public void run() {
        System.out.println("Nombre del hilo ReporteServiceTarea: " + Thread.currentThread().getName());
        this.reporteService.guardar(this.reporte);
        System.out.println("Terminada la ejecución de ReporteServiceTarea");
    }

}
