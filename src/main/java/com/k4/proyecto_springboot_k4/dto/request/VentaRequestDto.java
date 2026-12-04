package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

/*
* {
*   total: 45000,
*   cliente: 1002,
*   vueltos: 90000
* }
* */
public record VentaRequestDto(
        @NotNull(message = "El total no puede ser nulo")
        @Positive(message = "El total debe ser positivo ")
        BigDecimal total,
        Long cliente,
        @NotNull(message = "Los vueltos no puede ser nulo")
        @PositiveOrZero(message = "Los vueltos debem ser positivos o cero ")
                              BigDecimal vueltos) {
}
