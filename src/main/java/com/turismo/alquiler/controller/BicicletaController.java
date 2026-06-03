// Paquete de controladores: clases que exponen endpoints HTTP.
package com.turismo.alquiler.controller;

// DTO que se devuelve al cliente cuando se consulta o crea una bicicleta.
import com.turismo.alquiler.dto.BicicletaDTO;
// DTO que representa el JSON recibido para crear una bicicleta.
import com.turismo.alquiler.dto.CrearBicicletaRequest;
// Entidad interna usada por el servicio al buscar por codigo.
import com.turismo.alquiler.entity.Bicicleta;
// Enum usado para filtrar bicicletas por tipo.
import com.turismo.alquiler.enums.TipoBicicleta;
// Servicio que contiene la logica de negocio de bicicletas.
import com.turismo.alquiler.service.BicicletaService;
// Activa validaciones declaradas en el DTO.
import jakarta.validation.Valid;
// Permite inyectar dependencias administradas por Spring.
import org.springframework.beans.factory.annotation.Autowired;
// Representa codigos HTTP como 201 Created.
import org.springframework.http.HttpStatus;
// Permite devolver cuerpo y codigo HTTP en la respuesta.
import org.springframework.http.ResponseEntity;
// Importa anotaciones REST: GetMapping, PostMapping, RequestBody, etc.
import org.springframework.web.bind.annotation.*;

// Lista de Java usada para devolver varias bicicletas.
import java.util.List;

// Indica que esta clase recibe peticiones REST y responde normalmente en JSON.
@RestController
// Define la ruta base para todos los endpoints de este controlador.
@RequestMapping("/api/bicicletas")
// Permite llamadas desde cualquier origen; util si hay frontend separado.
@CrossOrigin(origins = "*")
public class BicicletaController {

    // Inyecta el servicio de bicicletas; el controller delega la logica en esta clase.
    @Autowired
    private BicicletaService bicicletaService;

    // Atiende POST /api/bicicletas para registrar una bicicleta nueva.
    @PostMapping
    // @RequestBody lee el JSON; @Valid ejecuta validaciones; ResponseEntity controla el HTTP devuelto.
    public ResponseEntity<BicicletaDTO> registrar(@RequestBody @Valid CrearBicicletaRequest request) {
        // Llama al servicio con los datos ya validados del request.
        BicicletaDTO bicicleta = bicicletaService.registrarBicicleta(request.getCodigo(), request.getTipo());
        // Devuelve 201 Created porque se creo un recurso nuevo.
        return ResponseEntity.status(HttpStatus.CREATED).body(bicicleta);
    }

    // Atiende GET /api/bicicletas/{codigo} para buscar una bicicleta especifica.
    @GetMapping("/{codigo}")
    // @PathVariable toma el valor dinamico de la URL y lo pasa al metodo.
    public ResponseEntity<BicicletaDTO> obtenerPorCodigo(@PathVariable String codigo) {
        // Busca la entidad; si no existe, el servicio lanza una excepcion controlada.
        Bicicleta bicicleta = bicicletaService.obtenerPorCodigo(codigo);
        // Convierte la entidad a DTO antes de responder, para no exponer el modelo interno.
        return ResponseEntity.ok(bicicletaService.convertirADTO(bicicleta));
    }

    // Atiende GET /api/bicicletas para listar todo el inventario.
    @GetMapping
    public ResponseEntity<List<BicicletaDTO>> listarTodas() {
        // Devuelve 200 OK con la lista de bicicletas.
        return ResponseEntity.ok(bicicletaService.listarTodas());
    }

    // Atiende GET /api/bicicletas/disponibles y permite filtrar por tipo si viene query param.
    @GetMapping("/disponibles")
    public ResponseEntity<List<BicicletaDTO>> listarDisponibles(
            // required=false hace que el parametro sea opcional.
            @RequestParam(required = false) TipoBicicleta tipo) {
        // El servicio decide si consulta todas las disponibles o solo las del tipo recibido.
        return ResponseEntity.ok(bicicletaService.listarDisponibles(tipo));
    }
}
