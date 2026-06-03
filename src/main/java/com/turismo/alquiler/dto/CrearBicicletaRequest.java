// Paquete de DTOs de entrada y salida.
package com.turismo.alquiler.dto;

// Enum que representa el tipo de bicicleta permitido.
import com.turismo.alquiler.enums.TipoBicicleta;
// Valida que un texto no sea null ni vacio.
import jakarta.validation.constraints.NotBlank;
// Valida que un objeto no sea null.
import jakarta.validation.constraints.NotNull;

// DTO que representa el JSON para crear una bicicleta.
public class CrearBicicletaRequest {

    // Codigo obligatorio de la bicicleta.
    @NotBlank(message = "El codigo es requerido")
    private String codigo;

    // Tipo obligatorio: debe coincidir con un valor de TipoBicicleta.
    @NotNull(message = "El tipo de bicicleta es requerido")
    private TipoBicicleta tipo;

    public CrearBicicletaRequest() {
    }

    public CrearBicicletaRequest(String codigo, TipoBicicleta tipo) {
        this.codigo = codigo;
        this.tipo = tipo;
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
}
