package com.example.servicioreactivo.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("servicios1")
public record Servicio(
        @Id Long id,
        @NotBlank String nombre,
        @NotNull @DecimalMin(value = "0.0", inclusive = true) BigDecimal precio
) {}
