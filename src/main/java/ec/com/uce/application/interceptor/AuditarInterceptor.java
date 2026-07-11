package ec.com.uce.application.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.application.service.AuditoriaService;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @Inject
    private AuditoriaService auditarService;
    
    @AroundInvoke
    public Object medirTiempoGuardar(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();
        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoTotal = fin - inicio;
            System.out.println("Tiempo total de ejecución del método " + context.getMethod().getName() + ": "
                    + tiempoTotal + " ms");

            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(context.getMethod().getName());
            auditoria.setArgumentos(resumirArgumentos(context.getParameters()));
            auditoria.setFechaHoraEjecucion(LocalDateTime.now());
            auditoria.setTiempoEjecucionMs((Long) tiempoTotal);
            this.auditarService.insertar(auditoria);
        }
    }

    private String resumirArgumentos(Object[] parametros) {
        String argumentos = Arrays.toString(parametros);
        if (argumentos.length() <= 255) {
            return argumentos;
        }

        return argumentos.substring(0, 252) + "...";
    }

}