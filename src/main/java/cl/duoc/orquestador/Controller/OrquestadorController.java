package cl.duoc.orquestador.Controller;

import cl.duoc.orquestador.DTO.OrquestadorDTO;
import cl.duoc.orquestador.Service.OrquestadorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;


@RestController
@RequestMapping("/externos")

public class OrquestadorController {

    private final OrquestadorService orquestadorService;

    public OrquestadorController (OrquestadorService orquestadorService){
        this.orquestadorService = orquestadorService;
    }
    @GetMapping("/posts")
    public ResponseEntity<List<OrquestadorDTO>> getAllPosts() {
        List<OrquestadorDTO> posts = orquestadorService.obtenerTodosLosPostsSync();
        return ResponseEntity.ok(posts);
}
    @GetMapping("/posts/{id}")
    public ResponseEntity<OrquestadorDTO> getPostById(@Valid  @PathVariable Long id) {
        OrquestadorDTO post = orquestadorService.obtenerPostPorIdSync(id);
        return ResponseEntity.ok(post);
    }
    @GetMapping(value = "/posts/reactivo", produces = "application/json")
    public Flux<OrquestadorDTO> getAllPostsReactivo() {
        return orquestadorService.obtenerTodosLosPost();
    }
    @PostMapping("/posts")
    public Mono<OrquestadorDTO> crearPost(@Valid @RequestBody OrquestadorDTO post) {
        return orquestadorService.crearPost(post);
    }

}