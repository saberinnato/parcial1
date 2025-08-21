package com.example.servicioreactivo.service;

import com.example.servicioreactivo.model.Servicio;
import com.example.servicioreactivo.repository.ServicioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ServicioService {

    private final ServicioRepository repo;

    public ServicioService(ServicioRepository repo) {
        this.repo = repo;
    }

    public Flux<Servicio> findAll() {
        return repo.findAll();
    }

    public Mono<Servicio> findById(Long id) {
        return repo.findById(id);
    }

    public Mono<Servicio> create(Servicio s) {
        return repo.save(new Servicio(null, s.nombre(), s.precio()));
    }

    public Mono<Servicio> update(Long id, Servicio s) {
        return repo.existsById(id).flatMap(exists -> {
            if (!exists) {
                return Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado"));
            }
            return repo.save(new Servicio(id, s.nombre(), s.precio()));
        });
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}
