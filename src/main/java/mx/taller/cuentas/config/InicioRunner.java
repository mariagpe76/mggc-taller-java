package mx.taller.cuentas.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import mx.taller.cuentas.service.NumeroCuentaService;

@Component
@Slf4j
//@Getter

public class InicioRunner implements CommandLineRunner {

    private final NumeroCuentaService numeroCuentaService;

    public InicioRunner(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Override
    public void run(String... args) throws Exception {
        log.debug("Iniciando la aplicación...");
        log.debug("Siguiente numero: {}", numeroCuentaService.siguiente());
    }
    
}
