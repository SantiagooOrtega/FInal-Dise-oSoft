// Paquete de servicios: lógica de negocio de alquileres.
package com.turismo.alquiler.service;

import com.turismo.alquiler.dto.AlquilerDTO;
import com.turismo.alquiler.entity.Alquiler;
import com.turismo.alquiler.entity.Bicicleta;
import com.turismo.alquiler.enums.EstadoAlquiler;
import com.turismo.alquiler.enums.EstadoBicicleta;
import com.turismo.alquiler.exception.AlquilerNotFoundException;
import com.turismo.alquiler.exception.AlquilerYaFinalizadoException;
import com.turismo.alquiler.exception.BicicletaNoDisponibleException;
import com.turismo.alquiler.model.BicicletaAlquilable;
import com.turismo.alquiler.model.VehiculoAlquilable;
import com.turismo.alquiler.repository.AlquilerRepository;
import com.turismo.alquiler.service.calculo.CalculadoraCosto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio central de alquileres.
 *
 * HERENCIA + POLIMORFISMO en acción:
 *   - Convierte la entidad Bicicleta (documento de MongoDB) en un VehiculoAlquilable (BicicletaAlquilable),
 *     que hereda comportamiento de la clase abstracta.
 *   - Delega el cálculo de costos a CalculadoraCosto (interfaz polimórfica).
 *     Si mañana se necesita otra regla de cobro, solo se agrega otra implementación.
 *
 * ARQUITECTURA POR CAPAS:
 *   Controller → AlquilerService → {BicicletaService, CalculadoraCosto, AlquilerRepository}
 */
@Service
@Transactional
public class AlquilerService {

    @Autowired
    private AlquilerRepository alquilerRepository;

    @Autowired
    private BicicletaService bicicletaService;

    /**
     * Calculadora de costos inyectada.
     * POLIMORFISMO: el servicio trabaja contra la interfaz CalculadoraCosto,
     * no contra una implementación concreta. Se puede intercambiar en tiempo
     * de ejecución o en tests sin modificar este servicio.
     */
    @Autowired
    private CalculadoraCosto calculadoraCosto;

    // ── Caso de uso: iniciar alquiler ──────────────────────────────────────

    public AlquilerDTO iniciarAlquiler(String codigoBicicleta, String cliente,
                                       LocalDateTime horaInicio, int duracionEstimadaHoras) {

        // 1. Obtener la entidad desde la capa de datos (MongoDB).
        Bicicleta bicicleta = bicicletaService.obtenerPorCodigo(codigoBicicleta);

        // 2. Construir el modelo de dominio (HERENCIA).
        //    BicicletaAlquilable extiende VehiculoAlquilable; tiene getTarifaHora() propio.
        VehiculoAlquilable vehiculo = new BicicletaAlquilable(
            bicicleta.getCodigo(), bicicleta.getTipo(), bicicleta.getEstado()
        );

        // 3. Validar disponibilidad usando el método heredado estaDisponible().
        //    VehiculoAlquilable.estaDisponible() es el método concreto común.
        if (!vehiculo.estaDisponible()) {
            throw new BicicletaNoDisponibleException(
                "La bicicleta " + codigoBicicleta + " no está disponible. " +
                "Estado actual: " + bicicleta.getEstado() +
                " — " + vehiculo.getDescripcion()  // getDescripcion() es polimórfico
            );
        }

        // 4. Crear entidad alquiler y persistir.
        Alquiler alquiler = new Alquiler();
        alquiler.setBicicleta(bicicleta);
        alquiler.setCliente(cliente);
        alquiler.setHoraInicio(horaInicio);
        alquiler.setHoraFinEstimada(horaInicio.plusHours(duracionEstimadaHoras));
        alquiler.setEstado(EstadoAlquiler.EN_CURSO);
        alquiler.setFechaCreacion(LocalDateTime.now());

        bicicletaService.cambiarEstado(bicicleta, EstadoBicicleta.ALQUILADA);

        return convertirADTO(alquilerRepository.save(alquiler));
    }

    // ── Caso de uso: finalizar alquiler ────────────────────────────────────

    public AlquilerDTO finalizarAlquiler(String alquilerId, LocalDateTime horaFinReal) {

        // 1. Buscar el alquiler; 404 si no existe.
        Alquiler alquiler = alquilerRepository.findById(alquilerId)
            .orElseThrow(() -> new AlquilerNotFoundException(
                "Alquiler " + alquilerId + " no existe"));

        // 2. Validar que no esté ya finalizado (RN-05).
        if (alquiler.getEstado() == EstadoAlquiler.FINALIZADO) {
            throw new AlquilerYaFinalizadoException(
                "El alquiler " + alquilerId + " ya fue finalizado");
        }

        // 3. Construir el modelo de dominio para usar los métodos polimórficos.
        //    HERENCIA + POLIMORFISMO: BicicletaAlquilable hereda calcularCostoBase()
        //    de VehiculoAlquilable, que internamente llama a getTarifaHora() sobreescrito.
        VehiculoAlquilable vehiculo = new BicicletaAlquilable(
            alquiler.getBicicleta().getCodigo(),
            alquiler.getBicicleta().getTipo(),
            alquiler.getBicicleta().getEstado()
        );

        // 4. Calcular costos usando la calculadora polimórfica (CalculadoraCosto).
        //    POLIMORFISMO DE INTERFAZ: el servicio depende de CalculadoraCosto
        //    y no de la clase concreta (CalculadoraEstandar) que Spring inyecta.
        BigDecimal costoBase = calculadoraCosto.calcularCostoBase(
            vehiculo, alquiler.getHoraInicio(), horaFinReal);

        BigDecimal multa = calculadoraCosto.calcularMulta(
            vehiculo, alquiler.getHoraFinEstimada(), horaFinReal);

        // 5. Actualizar entidad con los resultados.
        alquiler.setHoraFinReal(horaFinReal);
        alquiler.setCostoBase(costoBase);
        alquiler.setMulta(multa);
        alquiler.setCostoTotal(costoBase.add(multa != null ? multa : BigDecimal.ZERO));
        alquiler.setEstado(EstadoAlquiler.FINALIZADO);

        // 6. Liberar la bicicleta.
        bicicletaService.cambiarEstado(alquiler.getBicicleta(), EstadoBicicleta.DISPONIBLE);

        return convertirADTO(alquilerRepository.save(alquiler));
    }

    // ── Consultas ──────────────────────────────────────────────────────────

    public List<AlquilerDTO> obtenerHistorial(String codigoBicicleta) {
        Bicicleta bicicleta = bicicletaService.obtenerPorCodigo(codigoBicicleta);
        return alquilerRepository.findByBicicletaCodigoOrderByFechaCreacionDesc(bicicleta.getCodigo())
            .stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    public AlquilerDTO obtenerPorId(String id) {
        Alquiler alquiler = alquilerRepository.findById(id)
            .orElseThrow(() -> new AlquilerNotFoundException(
                "Alquiler " + id + " no existe"));
        return convertirADTO(alquiler);
    }

    // ── Mapeo interno ──────────────────────────────────────────────────────

    private AlquilerDTO convertirADTO(Alquiler alquiler) {
        return new AlquilerDTO(
            alquiler.getId(),
            alquiler.getBicicleta().getCodigo(),
            alquiler.getCliente(),
            alquiler.getHoraInicio(),
            alquiler.getHoraFinEstimada(),
            alquiler.getHoraFinReal(),
            alquiler.getDuracionRealHoras(),
            alquiler.getCostoBase(),
            alquiler.getMulta(),
            alquiler.getCostoTotal(),
            alquiler.getEstado(),
            alquiler.getFechaCreacion()
        );
    }
}
