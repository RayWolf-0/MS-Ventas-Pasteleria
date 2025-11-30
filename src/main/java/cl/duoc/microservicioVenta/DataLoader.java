package cl.duoc.microservicioVenta;

import java.time.LocalDate;
import java.util.Random;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import cl.duoc.microservicioVenta.model.Ventas;
import cl.duoc.microservicioVenta.service.VentasService;

@Component
public class DataLoader implements CommandLineRunner {

    private final Random random = new Random();
    private final VentasService ventasService;

    public DataLoader(VentasService ventasService) {
        this.ventasService = ventasService;
    }

    @Override
    public void run(String... args) throws Exception {

        // Usuarios REALES válidos
        String[] usuariosReales = {
            "U001", "U002", "USR01"
        };

        // Boletas REALES válidas
        String[] boletasReales = {
            "B01","B02","B03","B04","B05","B06","B07","B08","B09","B10",
            "B1001","B11","B12","B13","B14","B15","B16","B17","B18","B19",
            "B20","B2002","B2003"
        };

        for (int i = 0; i < 10; i++) {

            Ventas venta = new Ventas();

            // ID de venta (PK) — único
            venta.setIdVenta("V" + (1000 + random.nextInt(9000)));

            // Usuario existente
            venta.setIdUsuario(usuariosReales[random.nextInt(usuariosReales.length)]);

            // Fecha válida
            venta.setFechaVenta(LocalDate.now().minusDays(random.nextInt(30)));

            // Boleta existente (FK válida)
            venta.setIdBoleta(boletasReales[random.nextInt(boletasReales.length)]);

            // Monto válido
            venta.setMontoTotal(1000.0 + random.nextInt(49000));

            // Guardar
            ventasService.guardarVenta(venta);

            System.out.println("Venta guardada: " + venta.getIdVenta());
        }
    }
}




