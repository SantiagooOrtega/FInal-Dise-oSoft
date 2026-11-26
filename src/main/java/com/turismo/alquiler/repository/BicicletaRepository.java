// Paquete de repositorios: acceso a datos con Spring Data MongoDB.
package com.turismo.alquiler.repository;

// Entidad administrada por este repositorio.
import com.turismo.alquiler.entity.Bicicleta;
// Enum usado para consultas por estado.
import com.turismo.alquiler.enums.EstadoBicicleta;
// Enum usado para consultas por tipo.
import com.turismo.alquiler.enums.TipoBicicleta;
// MongoRepository ya trae CRUD, paginacion y consultas basicas para MongoDB.
import org.springframework.data.mongodb.repository.MongoRepository;
// Marca la interfaz como componente de persistencia.
import org.springframework.stereotype.Repository;

// Lista para consultas que devuelven varios registros.
import java.util.List;
// Optional expresa que una busqueda puede no encontrar resultado.
import java.util.Optional;

// Spring Data MongoDB crea automaticamente una implementacion de esta interfaz.
@Repository
public interface BicicletaRepository extends MongoRepository<Bicicleta, String> {
    // Busca por codigo unico; puede devolver vacio si no existe.
    Optional<Bicicleta> findByCodigo(String codigo);

    // Busca bicicletas por estado, por ejemplo todas las DISPONIBLE.
    List<Bicicleta> findByEstado(EstadoBicicleta estado);

    // Busca bicicletas que cumplan estado y tipo al mismo tiempo.
    List<Bicicleta> findByEstadoAndTipo(EstadoBicicleta estado, TipoBicicleta tipo);
}
