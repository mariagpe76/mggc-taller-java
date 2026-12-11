package mx.taller.cuentas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.taller.cuentas.exception.DatoInvalidoException;

@NoArgsConstructor(access = AccessLevel.PROTECTED) 
@Entity
@Getter
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "correo", unique = true)
    private String correo;

    @Column(name = "activo")
    private boolean activo;

    public Cliente(String nombre, String correo) {
        validarNombre(nombre);
        validarCorreo(correo);
        this.nombre = nombre;
        this.correo = correo;
        this.activo = true;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void actualizarNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre;
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }

    private static void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new DatoInvalidoException("El nombre es obligatorio");
        }
    }

    private static void validarCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            throw new DatoInvalidoException("El correo es obligatorio");
        }
        if (!correo.matches("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$")) {
            throw new DatoInvalidoException("El correo no tiene un formato válido");
        }
    }
}
