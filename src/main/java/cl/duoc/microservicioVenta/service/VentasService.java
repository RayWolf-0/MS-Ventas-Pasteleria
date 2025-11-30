package cl.duoc.microservicioVenta.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.microservicioVenta.client.BoletaClient;
import cl.duoc.microservicioVenta.model.Boleta;
import cl.duoc.microservicioVenta.model.Ventas;
import cl.duoc.microservicioVenta.repository.VentasRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class VentasService {

    @Autowired
    private VentasRepository ventasrepository;

    @Autowired
    private BoletaClient boletaClient;

    // LISTAR TODAS LAS VENTAS
    public List<Ventas> buscarVentas() {
        return ventasrepository.findAll();
    }

    // BUSCAR UNA VENTA POR ID
    public Ventas buscarUnaVenta(String idVenta) {
        return ventasrepository.findById(idVenta)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    // GUARDAR UNA VENTA
    public Ventas guardarVenta(Ventas ventaGuardar) {

        // 1. Crear boleta vía microservicio Boleta (WebClient)
        Boleta boleta = boletaClient.crearBoleta(ventaGuardar.getMontoTotal());

        if (boleta == null) {
            throw new RuntimeException("No se pudo generar la boleta");
        }

        // 2. Asignar ID de boleta a la venta
        ventaGuardar.setIdBoleta(boleta.getIdBoleta());

        // 3. Guardar la venta en Oracle
        return ventasrepository.save(ventaGuardar);
    }
}

