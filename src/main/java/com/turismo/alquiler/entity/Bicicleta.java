// Paquete de entidades: clases que Spring Data convierte en documentos de MongoDB.
package com.turismo.alquiler.entity;

// Estado actual de la bicicleta.
import com.turismo.alquiler.enums.EstadoBicicleta;
// Tipo de bicicleta y tarifa asociada.
import com.turismo.alquiler.enums.TipoBicicleta;
// Anotaciones de Spring Data MongoDB para mapear documentos.
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
// Excluye el campo de la serialización JSON para evitar referencia circular.
import com.fasterxml.jackson.annotation.JsonIgnore;

// Tipo de dato para fecha y hora.
import java.time.LocalDateTime;
// Implementacion de lista usada para inicializar alquileres.
import java.util.ArrayList;
// Interfaz de lista para la relacion uno a muchos.
import java.util.List;

// Indica que esta clase se guarda como documento en MongoDB.
@Document(collection = "bicicletas")
public class Bicicleta {

    // Llave primaria del documento MongoDB.
    @Id
    private String id;

    // Codigo unico de negocio.
    @Indexed(unique = true)
    private String codigo;

    // Tipo de bicicleta.
    private TipoBicicleta tipo;

    // Estado actual de la bicicleta.
    @Indexed
    private EstadoBicicleta estado;

    // Fecha en que se registro la bicicleta.
    private LocalDateTime fechaCreacion;

    // Historial referencial en memoria. Los alquileres reales se guardan en su coleccion.
    @Transient
    @JsonIgnore
    private List<Alquiler> alquileres = new ArrayList<>();

    // Constructor vacio requerido por Spring Data MongoDB.
    public Bicicleta() {
    }

    // Constructor con todos los campos para tests o usos puntuales.
    public Bicicleta(String id, String codigo, TipoBicicleta tipo, EstadoBicicleta estado,
                     LocalDateTime fechaCreacion, List<Alquiler> alquileres) {
        this.id = id;
        this.codigo = codigo;
        this.tipo = tipo;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.alquileres = alquileres != null ? alquileres : new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public TipoBicicleta getTipo() {
        return tipo;
    }

    public void setTipo(TipoBicicleta tipo) {
        this.tipo = tipo;
    }

    public EstadoBicicleta getEstado() {
        return estado;
    }

    public void setEstado(EstadoBicicleta estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public List<Alquiler> getAlquileres() {
        return alquileres;
    }

    public void setAlquileres(List<Alquiler> alquileres) {
        this.alquileres = alquileres != null ? alquileres : new ArrayList<>();
    }
}
