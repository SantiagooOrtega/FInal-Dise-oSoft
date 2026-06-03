// Paquete de repositorios: interfaces de acceso a base de datos.
package com.turismo.alquiler.repository;

// Entidad principal del repositorio.
import com.turismo.alquiler.entity.Alquiler;
// Entidad usada para buscar historial por bicicleta.
import com.turismo.alquiler.entity.Bicicleta;
// Enum usado para consultar alquileres por estado.
import com.turismo.alquiler.enums.EstadoAlquiler;
// Repositorio generico de Spring Data MongoDB.
import org.springframework.data.mongodb.repository.MongoRepository;
// Marca la interfaz como repositorio.
import org.springframework.stereotype.Repository;

// Lista para resultados multiples.
import java.util.List;
// Optional para resultados que pueden no existir.
import java.util.Optional;

// Spring Data MongoDB implementa esta interfaz en tiempo de ejecucion.
@Repository
public interface AlquilerRepository extends MongoRepository<Alquiler, String> {
    // Busca los alquileres de una bicicleta y los ordena del mas reciente al mas antiguo.
    List<Alquiler> findByBicicletaCodigoOrderByFechaCreacionDesc(String codigoBicicleta);

    // Busca alquileres por estado, por ejemplo todos los EN_CURSO.
    List<Alquiler> findByEstado(EstadoAlquiler estado);

    // Busca por id y estado a la vez; util para consultas mas especificas.
    Optional<Alquiler> findByIdAndEstado(String id, EstadoAlquiler estado);
}
