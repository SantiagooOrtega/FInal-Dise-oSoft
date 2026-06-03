// Paquete de DTOs: objetos que viajan entre API y cliente.
package com.turismo.alquiler.dto;

// Estado publico de la bicicleta.
import com.turismo.alquiler.enums.EstadoBicicleta;
// Tipo publico de la bicicleta.
import com.turismo.alquiler.enums.TipoBicicleta;

// Fecha de creacion devuelta al cliente.
import java.time.LocalDateTime;

// DTO de respuesta para bicicletas.
public class BicicletaDTO {
    // Id interno generado por base de datos.
    private String id;
    // Codigo de negocio visible para usuarios.
    private String codigo;
    // Tipo de bicicleta: URBANA, MONTAÑA o ELÉCTRICA.
    private TipoBicicleta tipo;
    // Estado actual de la bicicleta.
    private EstadoBicicleta estado;
    // Fecha en que se registro la bicicleta.
    private LocalDateTime fechaCreacion;

    public BicicletaDTO() {
    }

    public BicicletaDTO(String id, String codigo, TipoBicicleta tipo,
                        EstadoBicicleta estado, LocalDateTime fechaCreacion) {
        this.id = id;
        this.codigo = codigo;
        this.tipo = tipo;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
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
}
