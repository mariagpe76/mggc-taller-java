package mx.taller.cuentas.service.impl;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;
import mx.taller.cuentas.service.NumeroCuentaService;

//@Service
public class NumeroCuentaServiceImpl implements NumeroCuentaService {
    private final AtomicLong counter = new AtomicLong(1_000_000_000L);

    public String siguiente(){
        return Long.toString(counter.getAndIncrement());
    }
}
