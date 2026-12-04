package mx.taller.cuentas.model;

import java.math.BigDecimal;
import lombok.Getter;

import mx.taller.cuentas.exception.DatosInvalidosException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;

@Getter
public class Cuenta {
    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;

    public Cuenta(String numero, String nombre, BigDecimal saldo) {
        if (nombre == null || nombre.isBlank()) {
            throw new DatosInvalidosException("El nombre es obligatorio");
        }
        if (saldo == null || saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }
        this.numero = numero;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public void cargar(BigDecimal monto) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DatosInvalidosException("El monto a cargar debe ser positivo");
        }
        if(saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo = saldo.subtract(monto);
    }
}
