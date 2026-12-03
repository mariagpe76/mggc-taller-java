package mx.taller.cuentas.service.impl;

import mx.taller.cuentas.impl.NumeroCuentaServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl numeroCuentaService;

    @BeforeEach
    void setUp() {
        numeroCuentaService = new NumeroCuentaServiceImpl();
    }

    @Test
    void siguienteDevuelveDiezDigitos() {
        String numero = numeroCuentaService.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void llamadasConsecutivasDevuelvenNumerosConsecutivos() {
        long primero = Long.parseLong(numeroCuentaService.siguiente());
        long segundo = Long.parseLong(numeroCuentaService.siguiente());

        assertEquals(primero + 1, segundo);
    }
}
