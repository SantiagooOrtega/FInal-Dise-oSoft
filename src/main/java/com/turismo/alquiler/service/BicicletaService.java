// Paquete de servicios: contiene reglas de negocio y coordinacion con repositorios.
package com.turismo.alquiler.service;

// DTO usado para responder datos de bicicleta al cliente.
import com.turismo.alquiler.dto.BicicletaDTO;
// Entidad que representa un documento de la colección bicicletas.
import com.turismo.alquiler.entity.Bicicleta;
// Enum con los estados posibles de una bicicleta.
import com.turismo.alquiler.enums.EstadoBicicleta;
// Enum con los tipos y tarifas de bicicletas.
import com.turismo.alquiler.enums.TipoBicicleta;
// Excepcion personalizada cuando no existe una bicicleta.
import com.turismo.alquiler.exception.BicicletaNotFoundException;
// Repositorio que accede a la base de datos.
import com.turismo.alquiler.repository.BicicletaRepository;
// Permite inyectar dependencias administradas por Spring.
import org.springframework.beans.factory.annotation.Autowired;
// Marca la clase como servicio de negocio.
import org.springframework.stereotype.Service;
// Maneja transacciones de base de datos.
import org.springframework.transaction.annotation.Transactional;

// Lista de Java usada para devolver colecciones.
import java.time.LocalDateTime;
import java.util.List;
// Utilidad para transformar streams en listas.
import java.util.stream.Collectors;

// Registra esta clase como bean de servicio.
@Service
// Hace que sus metodos se ejecuten dentro de una transaccion.
@Transactional
public class BicicletaService {

    // Repositorio inyectado; Spring Data MongoDB crea la implementacion automaticamente.
    @Autowired
    private BicicletaRepository bicicletaRepository;

    // Caso de uso: registrar una bicicleta nueva.
    public BicicletaDTO registrarBicicleta(String codigo, TipoBicicleta tipo) {
        // Verifica que el codigo no exista, porque debe ser unico.
        if (bicicletaRepository.findByCodigo(codigo).isPresent()) {
            // IllegalArgumentException sera convertido en 400 por GlobalExceptionHandler.
            throw new IllegalArgumentException("El codigo " + codigo + " ya existe");
        }

        // Crea una entidad nueva en memoria.
        Bicicleta bicicleta = new Bicicleta();
        // Asigna el codigo recibido.
        bicicleta.setCodigo(codigo);
        // Asigna el tipo recibido.
        bicicleta.setTipo(tipo);
        // Toda bicicleta nueva inicia disponible.
        bicicleta.setEstado(EstadoBicicleta.DISPONIBLE);
        // En MongoDB asignamos la fecha desde la aplicacion.
        bicicleta.setFechaCreacion(LocalDateTime.now());

        // Guarda en base de datos y devuelve una version DTO.
        return convertirADTO(bicicletaRepository.save(bicicleta));
    }

    // Busca una bicicleta por su codigo de negocio.
    public Bicicleta obtenerPorCodigo(String codigo) {
        // findByCodigo retorna Optional; si esta vacio se lanza una excepcion clara.
        return bicicletaRepository.findByCodigo(codigo)
            .orElseThrow(() -> new BicicletaNotFoundException("Bicicleta " + codigo + " no encontrada"));
    }

    // Lista bicicletas disponibles; puede filtrar por tipo si el parametro no es null.
    public List<BicicletaDTO> listarDisponibles(TipoBicicleta tipo) {
        // Operador ternario: si hay tipo consulta estado+tipo, si no solo estado.
        List<Bicicleta> bicicletas = (tipo != null)
            ? bicicletaRepository.findByEstadoAndTipo(EstadoBicicleta.DISPONIBLE, tipo)
            : bicicletaRepository.findByEstado(EstadoBicicleta.DISPONIBLE);

        // Convierte cada entidad a DTO antes de devolverla.
        return bicicletas.stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    // Lista todas las bicicletas sin filtrar.
    public List<BicicletaDTO> listarTodas() {
        // findAll trae todas las filas; stream permite mapear entidad a DTO.
        return bicicletaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    // Cambia el estado de una bicicleta existente.
    public void cambiarEstado(Bicicleta bicicleta, EstadoBicicleta nuevoEstado) {
        // Modifica el objeto en memoria.
        bicicleta.setEstado(nuevoEstado);
        // Persiste el nuevo estado en base de datos.
        bicicletaRepository.save(bicicleta);
    }

    // Convierte una entidad interna a un DTO publico.
    public BicicletaDTO convertirADTO(Bicicleta bicicleta) {
        // El DTO contiene solo los campos que se quieren exponer por la API.
        return new BicicletaDTO(
            bicicleta.getId(),
            bicicleta.getCodigo(),
            bicicleta.getTipo(),
            bicicleta.getEstado(),
            bicicleta.getFechaCreacion()
        );
    }
}
