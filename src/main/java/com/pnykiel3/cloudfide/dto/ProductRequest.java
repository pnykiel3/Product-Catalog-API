package com.pnykiel3.cloudfide.dto;

import java.math.BigDecimal;
import java.util.Map;

public record ProductRequest(
        String name,
        String description,
        BigDecimal price,
        Long producerId,
        Map<String, String> attributes
) {}