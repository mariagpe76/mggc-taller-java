package mx.taller.cuentas.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import mx.taller.cuentas.resourse.CuentaResourse;
import mx.taller.cuentas.resourse.ClienteResource;
import mx.taller.cuentas.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas.mapper.ReglaNegocioExceptionMapper;

@Configuration
//@ComponentScan(basePackages = "mx.taller.cuentas.resourse")

public class JerseyConfig{
    @Bean
    public ResourceConfig resourceConfig() {        
        ResourceConfig config = new ResourceConfig();
        config.register(CuentaResourse.class);
        config.register(ClienteResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);
        config.register(ReglaNegocioExceptionMapper.class);
        return config;
    }
}
