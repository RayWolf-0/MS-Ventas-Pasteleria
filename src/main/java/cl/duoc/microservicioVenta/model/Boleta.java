package cl.duoc.microservicioVenta.model;

import lombok.Data;

@Data
public class Boleta {
    private String idBoleta;
    private String fechaEmision;
    private Double montoTotal;
}

