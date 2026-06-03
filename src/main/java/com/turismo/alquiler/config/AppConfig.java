// Paquete de configuracion: aqui van beans globales usados por la aplicacion.
package com.turismo.alquiler.config;

// ObjectMapper convierte objetos Java a JSON y JSON a objetos Java.
import com.fasterxml.jackson.databind.ObjectMapper;
// JavaTimeModule agrega soporte para LocalDateTime y otras clases modernas de fecha/hora.
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
// Clases de OpenAPI usadas para personalizar Swagger.
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
// Bean registra metodos productores de objetos administrados por Spring.
import org.springframework.context.annotation.Bean;
// Configuration indica que esta clase declara configuracion de Spring.
import org.springframework.context.annotation.Configuration;

// Indica a Spring que debe leer esta clase al crear el contexto.
@Configuration
public class AppConfig {

    // Declara un ObjectMapper como bean para que Spring lo pueda inyectar donde lo necesite.
    @Bean
    public ObjectMapper objectMapper() {
        // Crea el mapper encargado de serializar y deserializar JSON.
        ObjectMapper mapper = new ObjectMapper();
        // Registra soporte para tipos de fecha como LocalDateTime.
        mapper.registerModule(new JavaTimeModule());
        // Devuelve el bean configurado.
        return mapper;
    }

    // Declara la configuracion de OpenAPI que se ve en Swagger UI.
    @Bean
    public OpenAPI alquilerOpenAPI() {
        // Crea el objeto OpenAPI y le agrega metadatos de documentacion.
        return new OpenAPI()
            .info(new Info()
                .title("API de Alquiler de Bicicletas")
                .description("Sistema de gestión de alquiler de bicicletas urbanas. " +
                    "Permite registrar bicicletas, iniciar y finalizar alquileres, " +
                    "calcular costos automáticamente según tipo y aplicar multas por retraso.")
                .version("1.0.0")
                .contact(new Contact()
                    .name("Jacobo Solarte")
                    .email("contacto@turismo.com"))
                .license(new License()
                    .name("Prueba Técnica")));
    }
}
