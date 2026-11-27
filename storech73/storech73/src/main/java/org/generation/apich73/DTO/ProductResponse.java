package org.generation.apich73.DTO;
import org.generation.apich73.model.Product;
import java.math.BigDecimal;

public record ProductResponse(Long id,
                              String name,
                              String description,
                              BigDecimal price,
                              Integer stock,
                              String imagenUrl
){
    public static ProductResponse from (Product p){
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getImageUrl());
    }
}
