package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.ClienteNoEncontradoException;
import mx.taller.cuentas.exception.CorreoDuplicadoException;
import mx.taller.cuentas.model.Cliente;
import mx.taller.cuentas.repository.ClienteRepository;
import mx.taller.cuentas.service.ClienteService;

/**
 * El servicio de clientes recibe su dependencia (la interfaz del repositorio)
 * por constructor, para poder reemplazarla por un doble de Mockito en la prueba.
 */
@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente registrar(String nombre, String correo) {
        clienteRepository.findByCorreo(correo).ifPresent(c -> {
            throw new CorreoDuplicadoException(correo);
        });
        Cliente cliente = new Cliente(nombre, correo);
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente consultar(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
    }

    @Override
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente actualizarNombre(Long id, String nombre) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
        cliente.actualizarNombre(nombre);
        return clienteRepository.save(cliente);
    }

    @Override
    public void desactivar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
        cliente.desactivar();
        clienteRepository.save(cliente);
    }
}

