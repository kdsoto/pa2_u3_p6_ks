package ec.com.uce.application.interceptor;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@TiempoGuardar
@Priority(Interceptor.Priority.APPLICATION)
public class TiempoGuardarInterceptor {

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
        }
    }

}