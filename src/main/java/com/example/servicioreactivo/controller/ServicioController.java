package com.example.servicioreactivo.controller;

import com.example.servicioreactivo.model.Servicio;
import com.example.servicioreactivo.service.ServicioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    private final ServicioService service;

    public ServicioController(ServicioService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Servicio> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Servicio>> byId(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Servicio> create(@Valid @RequestBody Servicio body) {
        return service.create(body);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Servicio>> update(@PathVariable Long id, @Valid @RequestBody Servicio body) {
        return service.update(id, body).map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
