package com.pnykiel3.cloudfide.controller;

import com.pnykiel3.cloudfide.dto.ProducerRequest;
import com.pnykiel3.cloudfide.dto.ProducerResponse;
import com.pnykiel3.cloudfide.service.ProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/producers")
@RequiredArgsConstructor
public class ProducerController {

    private final ProducerService producerService;

    @GetMapping
    public ResponseEntity<List<ProducerResponse>> getAll() {
        return ResponseEntity.ok(
                producerService.findAll().stream()
                        .map(ProducerResponse::from)
                        .toList()
        );
    }

    @PostMapping
    public ResponseEntity<ProducerResponse> create(@RequestBody ProducerRequest request) {
        return ResponseEntity.ok(
                ProducerResponse.from(
                        producerService.create(request.name(), request.description())
                )
        );
    }
}