// Paquete de controladores: recibe peticiones HTTP relacionadas con alquileres.
package com.turismo.alquiler.controller;

// DTO de respuesta para alquileres.
import com.turismo.alquiler.dto.AlquilerDTO;
// DTO de entrada para iniciar alquiler.
import com.turismo.alquiler.dto.CrearAlquilerRequest;
// DTO de entrada para finalizar alquiler.
import com.turismo.alquiler.dto.FinalizarAlquilerRequest;
// Servicio con la logica de negocio de alquileres.
import com.turismo.alquiler.service.AlquilerService;
// Ejecuta validaciones declaradas en los DTOs.
import jakarta.validation.Valid;
// Inyeccion de dependencias de Spring.
import org.springframework.beans.factory.annotation.Autowired;
// Enum de codigos HTTP.
import org.springframework.http.HttpStatus;
// Respuesta HTTP con cuerpo y estado.
import org.springframework.http.ResponseEntity;
// Anotaciones REST de Spring.
import org.springframework.web.bind.annotation.*;

// Tipo usado para devolver listas de alquileres.
import java.util.List;

// Convierte la clase en controlador REST que devuelve JSON.
@RestController
// Ruta base: todos los endpoints empiezan por /api/alquileres.
@RequestMapping("/api/alquileres")
// Permite consumo desde otros dominios, por ejemplo un frontend.
@CrossOrigin(origins = "*")
public class AlquilerController {

    // Inyecta el servicio; aqui no se calcula ni se persiste directamente.
    @Autowired
    private AlquilerService alquilerService;

    // Atiende POST /api/alquileres/iniciar.
    @PostMapping("/iniciar")
    // Recibe un JSON validado con codigo de bicicleta, cliente, hora y duracion estimada.
    public ResponseEntity<AlquilerDTO> iniciar(@RequestBody @Valid CrearAlquilerRequest request) {
        // Delega al servicio el caso de uso completo de iniciar alquiler.
        AlquilerDTO alquiler = alquilerService.iniciarAlquiler(
            request.getCodigoBicicleta(),
            request.getCliente(),
            request.getHoraInicio(),
            request.getDuracionEstimadaHoras()
        );
        // Devuelve 201 Created porque se creo un alquiler.
        return ResponseEntity.status(HttpStatus.CREATED).body(alquiler);
    }

    // Atiende POST /api/alquileres/{id}/finalizar.
    @PostMapping("/{id}/finalizar")
    // Recibe el id por URL y la hora real de devolucion en el cuerpo.
    public ResponseEntity<AlquilerDTO> finalizar(@PathVariable String id,
        @RequestBody @Valid FinalizarAlquilerRequest request) {
        // El servicio valida, calcula costos, cambia estados y guarda.
        AlquilerDTO alquiler = alquilerService.finalizarAlquiler(id, request.getHoraFinReal());
        // Devuelve 200 OK con el alquiler finalizado.
        return ResponseEntity.ok(alquiler);
    }

    // Atiende GET /api/alquileres/bicicleta/{codigo}.
    @GetMapping("/bicicleta/{codigo}")
    public ResponseEntity<List<AlquilerDTO>> obtenerHistorial(@PathVariable String codigo) {
        // Devuelve el historial ordenado por fecha de creacion descendente.
        return ResponseEntity.ok(alquilerService.obtenerHistorial(codigo));
    }

    // Atiende GET /api/alquileres/{id}.
    @GetMapping("/{id}")
    public ResponseEntity<AlquilerDTO> obtenerPorId(@PathVariable String id) {
        // Busca un alquiler por identificador; si no existe se maneja como 404.
        return ResponseEntity.ok(alquilerService.obtenerPorId(id));
    }
}
