package mx.taller.cuentas.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.model.Cuenta;

/**
 * Prueba de persistencia: solo la capa JPA, con su propia base H2.
 */
@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    @DisplayName("save asigna un id y findById recupera desde la base los mismos datos guardados")
    void saveYFindByIdRecuperaDesdeLaBase() {
        Cuenta cuenta = new Cuenta("1234567890", "Ana Pérez", new BigDecimal("100.00"));

        Cuenta guardada = cuentaRepository.save(cuenta);
        Long id = guardada.getId();
        assertThat(id).isNotNull();

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada = cuentaRepository.findById(id);

        assertThat(encontrada).isPresent();
        assertThat(encontrada.get().getNumero()).isEqualTo("1234567890");
        assertThat(encontrada.get().getTitular()).isEqualTo("Ana Pérez");
        assertThat(encontrada.get().getSaldo()).isEqualByComparingTo("100.00");
        assertThat(encontrada.get().getEstatus()).isEqualTo(EstatusCuenta.ACTIVA);
    }

    @Test
    @DisplayName("findByNumero encuentra la cuenta por su número único")
    void findByNumeroEncuentraLaCuenta() {
        Cuenta cuenta = new Cuenta("1234567890", "Ana Pérez", new BigDecimal("100.00"));
        cuentaRepository.save(cuenta);

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada = cuentaRepository.findByNumero("1234567890");

        assertThat(encontrada).isPresent();
        assertThat(encontrada.get().getNumero()).isEqualTo("1234567890");
    }

    @Test
    @DisplayName("findByTitular devuelve las cuentas del titular buscado")
    void findByTitularDevuelveLaLista() {
        Cuenta cuenta = new Cuenta("1234567890", "Ana Pérez", new BigDecimal("100.00"));
        cuentaRepository.save(cuenta);

        entityManager.flush();
        entityManager.clear();

        List<Cuenta> encontradas = cuentaRepository.findByTitular("Ana Pérez");

        assertThat(encontradas)
                .extracting(Cuenta::getNumero)
                .contains("1234567890");
    }

    @Test
    @DisplayName("deleteById elimina la cuenta de la base")
    void deleteByIdEliminaLaCuenta() {
        Cuenta cuenta = new Cuenta("1234567890", "Ana Pérez", new BigDecimal("100.00"));
        Long id = cuentaRepository.save(cuenta).getId();

        entityManager.flush();
        entityManager.clear();

        cuentaRepository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        assertThat(cuentaRepository.findById(id)).isEmpty();
    }
}
