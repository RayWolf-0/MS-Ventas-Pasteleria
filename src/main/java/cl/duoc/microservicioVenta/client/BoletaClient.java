package cl.duoc.microservicioVenta.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import cl.duoc.microservicioVenta.model.Boleta;
import reactor.core.publisher.Mono;

@Component
public class BoletaClient {

    @Autowired
    private WebClient webClient;

    private final String BOLETA_URL = "http://localhost:8087/api/v1/boletas";

    public Boleta crearBoleta(Double montoTotal) {

        return webClient.post()
                .uri(BOLETA_URL + "?montoTotal=" + montoTotal)
                .retrieve()
                .bodyToMono(Boleta.class)
                .onErrorResume(e -> {
                    System.out.println("Error creando boleta: " + e.getMessage());
                    return Mono.empty();
                })
                .block();
    }
}




