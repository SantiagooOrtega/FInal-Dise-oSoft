// Define el paquete raiz de la aplicacion. Spring escanea este paquete y sus subpaquetes.
package com.turismo.alquiler;

// Importa la clase que arranca una aplicacion Spring Boot.
import org.springframework.boot.SpringApplication;
// Importa la anotacion que activa autoconfiguracion, escaneo de componentes y configuracion Spring.
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Marca esta clase como punto de entrada y configuracion principal de Spring Boot.
@SpringBootApplication
public class AlquilerApiApplication {

    // Metodo principal de Java: es lo primero que se ejecuta al iniciar la aplicacion.
    public static void main(String[] args) {
        // Levanta el contexto de Spring, crea los beans y arranca el servidor web embebido.
        SpringApplication.run(AlquilerApiApplication.class, args);
    }
}
