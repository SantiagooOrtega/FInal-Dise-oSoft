// Paquete de configuracion: carga inicial de datos en MongoDB.
package com.turismo.alquiler.config;

import com.turismo.alquiler.entity.Bicicleta;
import com.turismo.alquiler.enums.EstadoBicicleta;
import com.turismo.alquiler.enums.TipoBicicleta;
import com.turismo.alquiler.repository.BicicletaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// Inserta bicicletas de ejemplo al arrancar, solo si aun no existen (idempotente).
@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataSeeder implements CommandLineRunner {

    private final BicicletaRepository bicicletaRepository;

    public DataSeeder(BicicletaRepository bicicletaRepository) {
        this.bicicletaRepository = bicicletaRepository;
    }

    @Override
    public void run(String... args) {
        crearSiNoExiste("BIC-001", TipoBicicleta.URBANA, EstadoBicicleta.DISPONIBLE);
        crearSiNoExiste("BIC-002", TipoBicicleta.MONTAÑA, EstadoBicicleta.DISPONIBLE);
        crearSiNoExiste("BIC-003", TipoBicicleta.ELÉCTRICA, EstadoBicicleta.DISPONIBLE);
        crearSiNoExiste("BIC-004", TipoBicicleta.MONTAÑA, EstadoBicicleta.EN_MANTENIMIENTO);
        crearSiNoExiste("BIC-005", TipoBicicleta.URBANA, EstadoBicicleta.DISPONIBLE);
    }

    private void crearSiNoExiste(String codigo, TipoBicicleta tipo, EstadoBicicleta estado) {
        if (bicicletaRepository.findByCodigo(codigo).isEmpty()) {
            Bicicleta bicicleta = new Bicicleta();
            bicicleta.setCodigo(codigo);
            bicicleta.setTipo(tipo);
            bicicleta.setEstado(estado);
            bicicleta.setFechaCreacion(LocalDateTime.now());
            bicicletaRepository.save(bicicleta);
        }
    }
}
