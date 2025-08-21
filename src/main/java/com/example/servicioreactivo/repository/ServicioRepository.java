package com.example.servicioreactivo.repository;

import com.example.servicioreactivo.model.Servicio;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository extends ReactiveCrudRepository<Servicio, Long> {
}
