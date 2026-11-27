package org.generation.apich73.DTO;

//Oermiten el tipo o anotación sin escribir usu nombre cualificado
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;
//record nos sirve para transportar datos
public record ProductRequest(
        @NotNull @NotBlank @Size(max = 50) String name,
        @Size(max = 250) String description,
        @NotBlank @DecimalMin("0.01") @Digits(integer=7,fraction = 2) BigDecimal price,
        @NotNull @NotBlank @Min(0) Integer stock,
        @NotBlank @Size(max = 250) String imageUrl
){}
