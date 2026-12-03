package mx.taller.cuentas.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import mx.taller.cuentas.impl.NumeroCuentaServiceImpl;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class NumeroCuentaServiceContextTest {

    private final NumeroCuentaService numeroCuentaService;

    @Autowired
    NumeroCuentaServiceContextTest(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Test
    void beanExisteYEsInstanciaDeImpl() {
        assertNotNull(numeroCuentaService);
        assertInstanceOf(NumeroCuentaServiceImpl.class, numeroCuentaService);
    }

    @Test
    void beanDevuelveNumeroDe10Digitos() {
        String numero = numeroCuentaService.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }
}