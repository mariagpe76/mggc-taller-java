package mx.taller.cuentas.model;

import java.math.BigDecimal;
import lombok.Getter;

import mx.taller.cuentas.exception.SaldoInsuficienteException;

@Getter
public class Cuenta {
    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;

    public Cuenta(String numero, String nombre, BigDecimal saldo) {
        this.numero = numero;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public void cargar(BigDecimal monto) {
        if(saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo = saldo.subtract(monto);
    }
}
