package com.pnykiel3.cloudfide.service;

import com.pnykiel3.cloudfide.model.Product;
import com.pnykiel3.cloudfide.model.ProductAttribute;
import com.pnykiel3.cloudfide.model.Producer;
import com.pnykiel3.cloudfide.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProducerService producerService;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    public Product create(String name, String description,
                          java.math.BigDecimal price, Long producerId,
                          Map<String, String> attributes) {
        Producer producer = producerService.findById(producerId);

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setProducer(producer);

        if (attributes != null) {
            List<ProductAttribute> attrList = attributes.entrySet().stream()
                    .map(entry -> {
                        ProductAttribute attr = new ProductAttribute();
                        attr.setKey(entry.getKey());
                        attr.setValue(entry.getValue());
                        attr.setProduct(product);
                        return attr;
                    })
                    .collect(Collectors.toList());
            product.setAttributes(attrList);
        }

        return productRepository.save(product);
    }

    public Product update(Long id, String name, String description,
                          java.math.BigDecimal price, Long producerId,
                          Map<String, String> attributes) {
        Product product = findById(id);

        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setProducer(producerService.findById(producerId));

        if (attributes != null) {
            product.getAttributes().clear();
            attributes.forEach((key, value) -> {
                ProductAttribute attr = new ProductAttribute();
                attr.setKey(key);
                attr.setValue(value);
                attr.setProduct(product);
                product.getAttributes().add(attr);
            });
        }

        return productRepository.save(product);
    }
}