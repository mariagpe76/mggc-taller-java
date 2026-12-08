package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.CuentaConSaldoException;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;

/**
 * Módulo 6: pruebas del servicio de cuentas con dobles de prueba (Mockito),
 * sin base de datos.
 */
@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    @DisplayName("P1: abrir pide el número a NumeroCuentaService, crea la cuenta y la guarda")
    void abrirCreaYGuardaLaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> {
            Cuenta cuenta = invocacion.getArgument(0);
            cuenta.setId(1L);
            return cuenta;
        });

        Cuenta cuenta = cuentaService.abrir("Ana López", new BigDecimal("100.00"));

        assertAll(
                () -> assertEquals(1L, cuenta.getId()),
                () -> assertEquals("1000000000", cuenta.getNumero()),
                () -> assertEquals("Ana López", cuenta.getTitular()));
        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P2: consultar devuelve la cuenta que da findById")
    void consultarDevuelveLaCuentaDelRepositorio() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta resultado = cuentaService.consultar(1L);

        assertSame(cuenta, resultado);
    }

    @Test
    @DisplayName("P3 (R5): consultar una cuenta inexistente lanza CuentaNoEncontradaException")
    void consultarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.consultar(99L));
    }

    @Test
    @DisplayName("P4: listar devuelve las cuentas que da findAll")
    void listarDevuelveLasCuentasDelRepositorio() {
        Cuenta cuenta1 = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        Cuenta cuenta2 = new Cuenta("1000000001", "Luis Pérez", new BigDecimal("50.00"));
        when(cuentaRepository.findAll()).thenReturn(List.of(cuenta1, cuenta2));

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
    }

    @Test
    @DisplayName("P5 (R5): actualizarTitular de una cuenta inexistente lanza CuentaNoEncontradaException y no guarda")
    void actualizarTitularCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.actualizarTitular(99L, "Ana María López"));
        verify(cuentaRepository, never()).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P6: actualizarTitular cambia el titular de la cuenta y la guarda")
    void actualizarTitularCambiaElTitularYGuarda() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> invocacion.getArgument(0));

        Cuenta resultado = cuentaService.actualizarTitular(1L, "Ana María López");

        assertEquals("Ana María López", resultado.getTitular());
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7 (R5): cerrar una cuenta inexistente lanza CuentaNoEncontradaException y no borra")
    void cerrarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.cerrar(99L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P8: cerrar una cuenta con saldo 0.00 la borra")
    void cerrarCuentaConSaldoCeroLaBorra() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("0.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        cuentaService.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("P9 (R6): cerrar una cuenta con saldo mayor que cero lanza CuentaConSaldoException y no borra")
    void cerrarCuentaConSaldoLanzaExcepcion() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        assertThrows(CuentaConSaldoException.class, () -> cuentaService.cerrar(1L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P10: si el repositorio falla al borrar, la excepción llega a quien llamó")
    void cerrarPropagaLaFallaDelRepositorio() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("0.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        doThrow(new IllegalStateException("Falló el borrado")).when(cuentaRepository).deleteById(1L);

        assertThrows(IllegalStateException.class, () -> cuentaService.cerrar(1L));
    }
}
