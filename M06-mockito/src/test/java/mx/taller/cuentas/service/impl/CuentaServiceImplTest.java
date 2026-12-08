package mx.taller.cuentas.service.impl;


import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


import java.math.BigDecimal;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;


@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {


    @Mock
    private CuentaRepository cuentaRepository;


    @Mock
    private NumeroCuentaService numeroCuentaService;


    @InjectMocks
    private CuentaServiceImpl cuentaService;


    @Test
    @DisplayName("P1: abrir solicita número, crea la cuenta y la guarda")
    void abrirCreaYGuardaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> {
            Cuenta c = invocacion.getArgument(0);
            c.setId(1L);
            return c;
        });


        Cuenta resultado = cuentaService.abrir("Ana López", new BigDecimal("100.00"));


        assertAll(
            () -> assertEquals(1L, resultado.getId()),
            () -> assertEquals("1000000000", resultado.getNumero()),
            () -> assertEquals("Ana López", resultado.getNombre())
        );
        verify(numeroCuentaService, times(1)).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }
}