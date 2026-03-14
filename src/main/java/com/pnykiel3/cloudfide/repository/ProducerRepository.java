package com.pnykiel3.cloudfide.repository;

import com.pnykiel3.cloudfide.model.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProducerRepository extends JpaRepository<Producer, Long> {
}