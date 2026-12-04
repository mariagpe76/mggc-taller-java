package mx.taller.cuentas.model;
import java.math.BigDecimal;
import mx.taller.cuentas.exception.DatosInvalidosException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;

public class CuentaTest {
    private Cuenta cuenta;

    @BeforeEach
    public void preparar() {
        cuenta = new Cuenta("1000000000", "Rocio Juarez", new BigDecimal("1000.00"));
    }

    @Test
    @DisplayName("Ciclo 1: Guarda el numero y nace sin ID")
    public void crearCuenta() {
        assertEquals("1000000000", cuenta.getNumero());
        assertNull(cuenta.getId());
    }

    @Test
    @DisplayName("Ciclo 8 R3: Guarda el ID y el numero")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(SaldoInsuficienteException.class, () -> 
            cuenta.cargar(new BigDecimal("1000.01")));
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("1000.00")));
    }

    @Test
    @DisplayName("No permite crear una cuenta con nombre invalido")
    public void noPermiteNombreInvalido() {
        assertThrows(DatosInvalidosException.class, () ->
            new Cuenta("1000000000", " ", new BigDecimal("1000.00")));
    }

    @Test
    @DisplayName("No permite crear una cuenta con saldo inicial negativo")
    public void noPermiteSaldoInicialNegativo() {
        assertThrows(MontoInvalidoException.class, () ->
            new Cuenta("1000000000", "Rocio Juarez", new BigDecimal("-2")));
    }

    /*@Test
    @DisplayName("No permite cargar un monto invalido")
    public void noPermiteCargarMontoInvalido() {
        assertThrows(DatosInvalidosException.class, () -> cuenta.cargar(null));
        assertThrows(DatosInvalidosException.class, () -> cuenta.cargar(BigDecimal.ZERO));
        assertThrows(DatosInvalidosException.class, () -> cuenta.cargar(new BigDecimal("-10.00")));
    }*/
}
