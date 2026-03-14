package com.pnykiel3.cloudfide.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "product_attributes")
public class ProductAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(name = "attribute_key")
    private String key;

    @Column(name = "attribute_value")
    private String value;
}