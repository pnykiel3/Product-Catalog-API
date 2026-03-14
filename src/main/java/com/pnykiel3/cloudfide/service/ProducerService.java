package com.pnykiel3.cloudfide.service;

import com.pnykiel3.cloudfide.model.Producer;
import com.pnykiel3.cloudfide.repository.ProducerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final ProducerRepository producerRepository;

    public List<Producer> findAll() {
        return producerRepository.findAll();
    }

    public Producer findById(Long id) {
        return producerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producer not found with id: " + id));
    }

    public Producer create(String name, String description) {
        Producer producer = new Producer();
        producer.setName(name);
        producer.setDescription(description);
        return producerRepository.save(producer);
    }
}