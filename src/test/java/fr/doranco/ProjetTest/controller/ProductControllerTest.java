package fr.doranco.ProjetTest.controller;

import fr.doranco.ProjetTest.model.Product;
import fr.doranco.ProjetTest.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class ProductControllerTest {

    @Test
    public void testGetAllProductsEndpoint() {
        ProductService service = Mockito.mock(ProductService.class);
        when(service.getAllProducts()).thenReturn(Collections.emptyList());

        ProductController controller = new ProductController(service);

        assertEquals(0, controller.getAllProducts().size());
    }

    @Test
    public void testCreateProductEndpoint() {
        ProductService service = Mockito.mock(ProductService.class);
        Product p = new Product();
        p.setName("New");
        when(service.createProduct(any(Product.class))).thenReturn(p);

        ProductController controller = new ProductController(service);

        ResponseEntity<Product> resp = controller.create(p);
        assertEquals(HttpStatus.CREATED, resp.getStatusCode());
        assertEquals("New", resp.getBody().getName());
    }
}
