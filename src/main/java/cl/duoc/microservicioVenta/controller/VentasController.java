package cl.duoc.microservicioVenta.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.microservicioVenta.Assembler.VentaAssemblerModel;
import cl.duoc.microservicioVenta.model.Ventas;
import cl.duoc.microservicioVenta.service.VentasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/v1/ventas")
public class VentasController {

    @Autowired
    private VentasService ventasservice;

    @Autowired
    private VentaAssemblerModel assembler;

    // -----------------------------------------------------------
    // GET: LISTAR TODAS LAS VENTAS
    // -----------------------------------------------------------
    @GetMapping
    @Operation(summary = "Listado de ventas", description = "Operación que lista todas las ventas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Se listaron correctamente las ventas",
            content = @Content(mediaType = "application/json",
                                schema = @Schema(implementation = Ventas.class))),
        @ApiResponse(responseCode = "404", description = "No hay ventas registradas",
            content = @Content(mediaType = "application/json",
                                schema = @Schema(type = "string", example = "No hay ventas")))
    })
    public ResponseEntity<?> listarVentas() {

        List<Ventas> ventas = ventasservice.buscarVentas();

        if (ventas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("No hay ventas");
        }

        return ResponseEntity.ok(assembler.toCollectionModel(ventas));
    }

    // -----------------------------------------------------------
    // GET: BUSCAR UNA VENTA POR ID
    // -----------------------------------------------------------
    @GetMapping("/{id_venta}")
    @Operation(summary = "Buscar una venta", description = "Operación que busca una venta por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Venta encontrada",
            content = @Content(mediaType = "application/json",
                                schema = @Schema(implementation = Ventas.class))),
        @ApiResponse(responseCode = "404", description = "Venta no encontrada",
            content = @Content(mediaType = "application/json",
                                schema = @Schema(type = "string", example = "Venta no encontrada")))
    })
    public ResponseEntity<?> buscarUnaVenta(@PathVariable String id_venta) {

        try {
            Ventas venta = ventasservice.buscarUnaVenta(id_venta);
            return ResponseEntity.ok(assembler.toModel(venta));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Venta no encontrada");
        }
    }

    // -----------------------------------------------------------
    // POST: CREAR UNA VENTA
    // -----------------------------------------------------------
    @PostMapping
    @Operation(summary = "Registrar una venta",
               description = "Endpoint que registra una nueva venta",
               requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                   description = "Objeto venta a registrar",
                   required = true,
                   content = @Content(schema = @Schema(implementation = Ventas.class))
               ))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Venta registrada correctamente",
            content = @Content(mediaType = "application/json",
                                schema = @Schema(implementation = Ventas.class))),
        @ApiResponse(responseCode = "500", description = "Error al registrar la venta",
            content = @Content(schema = @Schema(type = "string", example = "No se pudo registrar la venta")))
    })
    public ResponseEntity<?> guardarVenta(@RequestBody Ventas ventaguardar) {
        try {
            Ventas registrarventa = ventasservice.guardarVenta(ventaguardar);

            return ResponseEntity.ok(assembler.toModel(registrarventa));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("No se pudo registrar la venta");
        }
    }
}


