// Paquete de entidades: clases persistentes del dominio.
package com.turismo.alquiler.entity;

// Estado del alquiler: EN_CURSO o FINALIZADO.
import com.turismo.alquiler.enums.EstadoAlquiler;
// Validacion: texto obligatorio y no vacio.
import jakarta.validation.constraints.NotBlank;
// Validacion: valor obligatorio.
import jakarta.validation.constraints.NotNull;
// Anotaciones de Spring Data MongoDB para mapear documentos.
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

// BigDecimal representa valores monetarios.
import java.math.BigDecimal;
// Duration calcula diferencias entre fechas.
import java.time.Duration;
// LocalDateTime representa fecha y hora.
import java.time.LocalDateTime;

// Declara que esta clase se guarda como documento en MongoDB.
@Document(collection = "alquileres")
public class Alquiler {

    // Llave primaria del documento MongoDB.
    @Id
    private String id;

    // Bicicleta alquilada. En MongoDB se guarda como documento embebido.
    private Bicicleta bicicleta;

    // Cliente obligatorio.
    @NotBlank(message = "El nombre del cliente es requerido")
    @Indexed
    private String cliente;

    // Hora inicial obligatoria.
    @NotNull(message = "La hora de inicio es requerida")
    private LocalDateTime horaInicio;

    // Hora estimada obligatoria.
    @NotNull(message = "La hora fin estimada es requerida")
    private LocalDateTime horaFinEstimada;

    // Hora real de devolucion; puede ser null mientras el alquiler esta en curso.
    private LocalDateTime horaFinReal;

    // Costo base.
    private BigDecimal costoBase;

    // Multa calculada por retraso.
    private BigDecimal multa;

    // Total final: costoBase + multa.
    private BigDecimal costoTotal;

    // Estado del alquiler.
    @Indexed
    private EstadoAlquiler estado;

    // Fecha de creacion.
    private LocalDateTime fechaCreacion;

    // Constructor vacio requerido por Spring Data MongoDB.
    public Alquiler() {
    }

    // Constructor con todos los campos.
    public Alquiler(String id, Bicicleta bicicleta, String cliente,
                    LocalDateTime horaInicio, LocalDateTime horaFinEstimada,
                    LocalDateTime horaFinReal, BigDecimal costoBase, BigDecimal multa,
                    BigDecimal costoTotal, EstadoAlquiler estado, LocalDateTime fechaCreacion) {
        this.id = id;
        this.bicicleta = bicicleta;
        this.cliente = cliente;
        this.horaInicio = horaInicio;
        this.horaFinEstimada = horaFinEstimada;
        this.horaFinReal = horaFinReal;
        this.costoBase = costoBase;
        this.multa = multa;
        this.costoTotal = costoTotal;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalDateTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalDateTime getHoraFinEstimada() {
        return horaFinEstimada;
    }

    public void setHoraFinEstimada(LocalDateTime horaFinEstimada) {
        this.horaFinEstimada = horaFinEstimada;
    }

    public LocalDateTime getHoraFinReal() {
        return horaFinReal;
    }

    public void setHoraFinReal(LocalDateTime horaFinReal) {
        this.horaFinReal = horaFinReal;
    }

    public BigDecimal getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(BigDecimal costoBase) {
        this.costoBase = costoBase;
    }

    public BigDecimal getMulta() {
        return multa;
    }

    public void setMulta(BigDecimal multa) {
        this.multa = multa;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    public EstadoAlquiler getEstado() {
        return estado;
    }

    public void setEstado(EstadoAlquiler estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    // Metodo calculado: no es columna, se usa para mostrar duracion real.
    public double getDuracionRealHoras() {
        // Si aun no finaliza, no hay duracion real.
        if (horaFinReal == null) {
            return 0;
        }
        // Calcula diferencia entre inicio y fin real.
        Duration duracion = Duration.between(horaInicio, horaFinReal);
        // Convierte minutos a horas decimales.
        return duracion.toMinutes() / 60.0;
    }

    // Metodo calculado: duracion estimada entre inicio y fin estimado.
    public double getDuracionEstimadaHoras() {
        // Calcula diferencia entre inicio y fin estimado.
        Duration duracion = Duration.between(horaInicio, horaFinEstimada);
        // Convierte minutos a horas decimales.
        return duracion.toMinutes() / 60.0;
    }
}
