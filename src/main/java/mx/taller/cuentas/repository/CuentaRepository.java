package mx.taller.cuentas.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import mx.taller.cuentas.model.Cuenta;

/**
 * Material base del módulo 6. Las cuatro firmas son las mismas que tendrá
 * JpaRepository en el módulo 9: así las pruebas del servicio no cambian.
 */
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    Optional<Cuenta> findByNumero(String numero);

    List<Cuenta> findByTitular(String titular);

}
