package mx.taller.cuentas.resource;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.resourse.CuentaResourse;
import mx.taller.cuentas.service.CuentaService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class CuentaResourseTest {
    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResourse cuentaResource;

    @Test
    @DisplayName("Consultar responde 200 con la cuenta que devuelve el servicio")

    public void consultar200CuentaExistente(){
        Cuenta cuenta = new Cuenta("1000000001", "Hugo Estrada", new BigDecimal("100.00"));
        cuenta.setId(4L);
        when(cuentaService.consultar(4L)).thenReturn(cuenta);

        Cuenta cuentaEncontrada = cuentaResource.consultar(4L);

        assertEquals(cuenta, cuentaEncontrada);
    }

    @Test
    @DisplayName("Consultar una cuenta inexistente deja pasar la excepción")
    public void consultarInexistenteCuentaConException(){
        when(cuentaService.consultar(1001L)).thenThrow(CuentaNoEncontradaException.class);

        assertThrows(CuentaNoEncontradaException.class, () -> {
            cuentaResource.consultar(1001L);
        });
    }

    @Test
    @DisplayName("Abrir una cuenta regresa 201 y la locacion es /cuenta/21")
    public void abrirCuenta201() {
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setTitular("Ramiro Estrada");
        dto.setSaldoInicial(BigDecimal.TEN);

        Cuenta cuenta = new Cuenta("1000000002", "Ramiro Estrada", BigDecimal.TEN);
        cuenta.setId(1L);
        when(cuentaService.abrir("Ramiro Estrada", BigDecimal.TEN)).thenReturn(cuenta);

        Response response = cuentaResource.abrir(dto);

        assertEquals(201, response.getStatus());
        assertEquals("/cuentas/1", response.getLocation().getPath());
        verify(cuentaService).abrir(anyString(),any());
    }

    @Test
    @DisplayName("Cerrar cuenta verificada sin saldo")
    public void cerrarCuenta() {
        Response response = cuentaResource.cerrar(3L);

        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(3L);
    }

}
