package com.redNorte.ms_auth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MS Auth - RedNorte")
                        .version("1.0.0")
                        .description("API para autenticacion y registro de usuarios")
                        .contact(new Contact()
                                .name("Equipo RedNorte")
                                .email("contacto@rednorte.cl")))
                .servers(List.of(
                        new Server().url("http://localhost:8084").description("Servidor local")
                ));
    }
}
