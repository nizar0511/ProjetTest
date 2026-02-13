package fr.doranco.ProjetTest.service;

import fr.doranco.ProjetTest.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product createProduct(Product product);
}
