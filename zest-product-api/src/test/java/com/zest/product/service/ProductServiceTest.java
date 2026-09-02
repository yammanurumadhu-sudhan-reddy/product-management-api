package com.zest.product.service;

import com.zest.product.dto.product.ProductRequest;
import com.zest.product.entity.Product;
import com.zest.product.repository.ItemRepository;
import com.zest.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProductServiceTest {
    @Mock ProductRepository products;
    @Mock ItemRepository items;
    @Mock ProductAuditService audit;
    @InjectMocks ProductService service;

    ProductServiceTest() { MockitoAnnotations.openMocks(this); }

    @Test
    void shouldFindProductById() {
        Product p = new Product();
        p.setId(1L); p.setProductName("Laptop"); p.setCreatedBy("admin");
        when(products.findById(1L)).thenReturn(Optional.of(p));

        var result = service.findById(1L);

        assertEquals(1L, result.id());
        assertEquals("Laptop", result.productName());
    }

    @Test
    void shouldThrowWhenProductDoesNotExist() {
        when(products.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.findById(99L));
    }

    @Test
    void shouldCreateProduct() {
        Product saved = new Product();
        saved.setId(1L); saved.setProductName("Phone"); saved.setCreatedBy("admin");
        when(products.save(any(Product.class))).thenReturn(saved);

        var result = service.create(new ProductRequest("Phone"), "admin");

        assertEquals("Phone", result.productName());
        verify(products).save(any(Product.class));
        verify(audit).recordAsync("CREATED", 1L, "admin");
    }
}
