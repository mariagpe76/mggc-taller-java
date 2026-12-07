# Módulo 5 · Desarrollo guiado por pruebas (TDD) con JUnit 5 — solución

## Qué hay aquí

Esta carpeta muestra **cómo debe quedar tu proyecto `trabajo/cuentas-api/` al cerrar el módulo 5**. No se entrega al inicio: el instructor la comparte al cierre del módulo si hace falta, para que compares tu resultado o te pongas al día.

Es la solución del módulo 4 más el incremento del módulo 5 (este módulo no trae material base). El código final es el mismo que obtienes al seguir los ciclos; lo que **no** se puede ver aquí es el orden en que se escribió. Ese orden vive en el historial de commits de tu repositorio (ver "Historial esperado").

| Archivo | Estado |
|---|---|
| `src/main/java/mx/taller/cuentas/model/Cuenta.java` | **Nuevo** (ciclos 1 a 13) |
| `src/main/java/mx/taller/cuentas/enums/EstatusCuenta.java` | **Nuevo** (ciclo 9) |
| `src/main/java/mx/taller/cuentas/util/MontoUtil.java` | **Nuevo** (refactor) |
| `src/main/java/mx/taller/cuentas/exception/ReglaNegocioException.java` | **Nuevo** (ciclo 2) |
| `src/main/java/mx/taller/cuentas/exception/DatoInvalidoException.java` | **Nuevo** (ciclo 2) |
| `src/main/java/mx/taller/cuentas/exception/MontoInvalidoException.java` | **Nuevo** (ciclo 3) |
| `src/main/java/mx/taller/cuentas/exception/SaldoInsuficienteException.java` | **Nuevo** (ciclo 8) |
| `src/main/java/mx/taller/cuentas/exception/CuentaBloqueadaException.java` | **Nuevo** (ciclo 12) |
| `src/test/java/mx/taller/cuentas/model/CuentaTest.java` | **Nuevo** (13 pruebas, una por ciclo) |
| `src/test/java/mx/taller/cuentas/util/MontoUtilTest.java` | **Nuevo** (3 pruebas, refactor) |
| Todo lo demás (`InicioRunner`, `NumeroCuentaService`, sus pruebas, `application.properties`…) | Igual que en el módulo 4 |

## Qué se resolvió

| Momento | Qué se resolvió |
|---|---|
| Guiada, ciclos 1-8 | `Cuenta(numero, titular, saldoInicial)` con `@Getter` (Lombok) y `setId` a mano; R1 en el constructor (titular vacío o nulo → `DatoInvalidoException`; saldo inicial negativo o nulo → `MontoInvalidoException`); `abonar` y `cargar` con R2 (monto mayor que cero) y R3 (`SaldoInsuficienteException`) |
| Guiada, refactor | La validación repetida de montos sale a `MontoUtil.validarPositivo(BigDecimal)`, con `MontoUtilTest`; `abonar` y `cargar` la llaman |
| Autónoma, ciclos 9-13 | `EstatusCuenta` (`ACTIVA`, `BLOQUEADA`); toda cuenta nace `ACTIVA`; `bloquear()` y `desbloquear()`; R4: una cuenta bloqueada no acepta abonos ni cargos (`CuentaBloqueadaException`) |

Detalles que conviene revisar contra tu proyecto:

- **Jerarquía de excepciones:** todas extienden `ReglaNegocioException` (que extiende `RuntimeException`), y `MontoInvalidoException` extiende `DatoInvalidoException`. Las usarán los módulos 6, 7 y el proyecto final.
- **`BigDecimal` se compara con `compareTo`**, no con `equals`: `100.0` y `100.00` son iguales para `compareTo` y distintos para `equals`.
- **`id` vale `null`:** se asigna en el módulo 6. No hay `@Setter` de Lombok: el `setId` se escribe a mano para que sea el único setter.
- **Una operación rechazada no cambia el saldo:** las pruebas lo verifican después de cada `assertThrows`.

## Cómo comprobarlo

```bash
mvn test
```

**Debes ver:** `Tests run: 21, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS` (5 del módulo 4 + 13 de `CuentaTest` + 3 de `MontoUtilTest`).

## Historial esperado

Cada ciclo deja **dos commits**: primero la prueba en rojo, luego el código que la pasa. El refactor deja otros dos. Así, `git log --oneline` muestra que la prueba fue antes que el código:

```text
Rojo ciclo 1: crear cuenta
Verde ciclo 1: crear cuenta
Rojo ciclo 2: titular vacío
Verde ciclo 2: titular vacío
…
Rojo ciclo 7: cargar monto no positivo
Verde ciclo 7: cargar monto no positivo
Rojo refactor: MontoUtil valida montos
Refactor: Cuenta usa MontoUtil
Rojo ciclo 8: saldo insuficiente
Verde ciclo 8: saldo insuficiente
…
Rojo ciclo 13: bloqueada no acepta cargos
Verde ciclo 13: bloqueada no acepta cargos
```

Un commit "Verde" que agrega una prueba nueva, o un commit de código sin su "Rojo" antes, es la señal de que el ciclo se rompió.

## Si te atrasaste

1. Copia esta carpeta completa como `taller-java/trabajo/cuentas-api/` (sin `target/`).
2. Comprueba con `mvn test`.
3. Haz un commit "Agrega cuentas-api del módulo 5" y el tag `m05`. Ese commit no tiene historial test-primero: díselo al instructor para que lo tome en cuenta en la lista de cotejo.
