package fr.doranco.ProjetTest.service;

import fr.doranco.ProjetTest.model.Product;
import fr.doranco.ProjetTest.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductServiceImpl service;

    @Test
    public void testGetAllProducts() {
        Product p1 = new Product();
        p1.setId(1L);
        p1.setName("A");
        Product p2 = new Product();
        p2.setId(2L);
        p2.setName("B");

        when(repository.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        verify(repository).findAll();
    }

    @Test
    public void testCreateProduct() {
        Product p = new Product();
        p.setName("New");

        when(repository.save(any(Product.class))).thenAnswer(i -> {
            Product arg = i.getArgument(0);
            arg.setId(10L);
            return arg;
        });

        Product created = service.createProduct(p);

        assertNotNull(created.getId());
        assertEquals("New", created.getName());
        assertNotNull(created.getCreatedAt());
        verify(repository).save(any(Product.class));
    }

    @Test
    public void testGetProductByIdFound() {
        Product p = new Product();
        p.setId(5L);
        p.setName("X");

        when(repository.findById(5L)).thenReturn(Optional.of(p));

        Product out = service.getProductById(5L);

        assertEquals(5L, out.getId());
    }

    @Test
    public void testGetProductByIdNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getProductById(99L));
        assertTrue(ex.getMessage().contains("introuvable"));
    }
}
