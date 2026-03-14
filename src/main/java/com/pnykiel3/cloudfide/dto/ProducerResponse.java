package com.pnykiel3.cloudfide.dto;

import com.pnykiel3.cloudfide.model.Producer;

public record ProducerResponse(
        Long id,
        String name,
        String description
) {
    public static ProducerResponse from(Producer producer) {
        return new ProducerResponse(
                producer.getId(),
                producer.getName(),
                producer.getDescription()
        );
    }
}