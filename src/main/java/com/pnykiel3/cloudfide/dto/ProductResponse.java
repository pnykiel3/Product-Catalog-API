package com.pnykiel3.cloudfide.dto;

import com.pnykiel3.cloudfide.model.Product;
import java.math.BigDecimal;
import java.util.Map;
import java.util.stream.Collectors;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String producerName,
        Map<String, String> attributes
) {
    public static ProductResponse from(Product product) {
        Map<String, String> attrs = product.getAttributes() == null ? Map.of() :
                product.getAttributes().stream()
                        .collect(Collectors.toMap(
                                a -> a.getKey(),
                                a -> a.getValue()
                        ));

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getProducer().getName(),
                attrs
        );
    }
}