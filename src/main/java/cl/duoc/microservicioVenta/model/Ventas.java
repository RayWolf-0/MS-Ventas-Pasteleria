package cl.duoc.microservicioVenta.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "VENTA")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Entidad que representa una venta")
public class Ventas {

    @Id
    @Column(name = "ID_VENTA", nullable = false, length = 20)
    private String idVenta;

    @Column(name = "ID_USUARIO", length = 20)
    private String idUsuario;

    @Column(name = "FECHA_VENTA", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaVenta;

    @Column(name = "MONTO_TOTAL", nullable = false)
    private Double montoTotal;

    @Column(name = "ID_BOLETA", length = 10)
    private String idBoleta;
}


