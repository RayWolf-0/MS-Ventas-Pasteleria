package cl.duoc.microservicioVenta.Assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import cl.duoc.microservicioVenta.controller.VentasController;
import cl.duoc.microservicioVenta.model.Ventas;

@Component
public class VentaAssemblerModel implements RepresentationModelAssembler<Ventas, EntityModel<Ventas>> {

    @Override
    public EntityModel<Ventas> toModel(Ventas v) {
        return EntityModel.of(
            v,
            linkTo(methodOn(VentasController.class).buscarUnaVenta(v.getIdVenta()))
                    .withRel("venta-encontrada"),

            linkTo(methodOn(VentasController.class).listarVentas())
                    .withRel("todas-las-ventas")
        );
    }
}


