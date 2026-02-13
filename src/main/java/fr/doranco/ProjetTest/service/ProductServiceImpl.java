package fr.doranco.ProjetTest.service;

import fr.doranco.ProjetTest.model.Product;
import fr.doranco.ProjetTest.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    public Product createProduct(Product product) {
        product.setCreatedAt(LocalDateTime.now());
        return repository.save(product);
    }
}
