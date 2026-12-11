package mx.taller.cuentas.service;

import java.util.List;

import mx.taller.cuentas.model.Cliente;

/** El contrato del servicio de clientes. */
public interface ClienteService {

    Cliente registrar(String nombre, String correo);

    Cliente consultar(Long id);

    List<Cliente> listar();

    Cliente actualizarNombre(Long id, String nombre);

    void desactivar(Long id);
}
