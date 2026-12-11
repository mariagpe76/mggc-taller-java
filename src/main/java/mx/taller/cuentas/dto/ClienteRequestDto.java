package mx.taller.cuentas.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * Cuerpo JSON de POST /clientes y de PUT /clientes/{id}.
 * En PUT solo se usa el nombre. Jackson lo llena con el constructor vacío y los setters.
 */
@Getter
@Setter
public class ClienteRequestDto {

    private String nombre;
    private String correo;
}

