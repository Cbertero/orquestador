package cl.duoc.orquestador.Service;


import cl.duoc.orquestador.DTO.OrquestadorDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service

public class OrquestadorService {

    private final WebClient webClient;


    public OrquestadorService (WebClient jsonPlaceHolderWebClient){
        this.webClient = jsonPlaceHolderWebClient;


    }

    public Flux <OrquestadorDTO> obtenerTodosLosPost(){
        return webClient.get()
                .uri("/producto")
                .retrieve()
                .bodyToFlux(OrquestadorDTO.class);

    }

    public Mono<OrquestadorDTO> obtenerPostPorId(Long id) {
        return webClient.get()
                .uri("/buscar/{id}", id)
                .retrieve()
                .bodyToMono(OrquestadorDTO.class);



}

    public List<OrquestadorDTO> obtenerTodosLosPostsSync() {
        return obtenerTodosLosPost().collectList().block();
}
    public OrquestadorDTO obtenerPostPorIdSync(Long id) {
        return obtenerPostPorId(id).block();
    }
    public Mono<OrquestadorDTO> crearPost(OrquestadorDTO post) {
        return webClient.post()
                .uri("/producto")
                .bodyValue(post)
                .retrieve()
                .bodyToMono(OrquestadorDTO.class);
    }


}
