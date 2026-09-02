package com.zest.product.service;

import com.zest.product.dto.common.PageResponse;
import com.zest.product.dto.item.ItemResponse;
import com.zest.product.dto.product.*;
import com.zest.product.entity.Product;
import com.zest.product.exception.ResourceNotFoundException;
import com.zest.product.repository.*;
import java.time.Instant;
import java.util.List;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository products;
    private final ItemRepository items;
    private final ProductAuditService audit;

    public ProductService(ProductRepository products, ItemRepository items, ProductAuditService audit) {
        this.products=products; this.items=items; this.audit=audit;
    }

    @Transactional
    public ProductResponse create(ProductRequest request, String username) {
        Product p = new Product();
        p.setProductName(request.productName().trim());
        p.setCreatedBy(username);
        p.setCreatedOn(Instant.now());
        Product saved = products.save(p);
        audit.recordAsync("CREATED", saved.getId(), username);
        return toResponse(saved);
    }

    @Transactional(readOnly=true)
    public PageResponse<ProductResponse> findAll(int page, int size) {
        Page<Product> result = products.findAll(PageRequest.of(page, size, Sort.by("id").descending()));
        return new PageResponse<>(result.getContent().stream().map(this::toResponse).toList(),
            result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    @Transactional(readOnly=true)
    public ProductResponse findById(Long id) {
        return toResponse(get(id));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request, String username) {
        Product p = get(id);
        p.setProductName(request.productName().trim());
        p.setModifiedBy(username);
        p.setModifiedOn(Instant.now());
        Product saved = products.save(p);
        audit.recordAsync("UPDATED", saved.getId(), username);
        return toResponse(saved);
    }

    @Transactional
    public void delete(Long id, String username) {
        Product p = get(id);
        products.delete(p);
        audit.recordAsync("DELETED", id, username);
    }

    @Transactional(readOnly=true)
    public List<ItemResponse> items(Long productId) {
        get(productId);
        return items.findByProductId(productId).stream()
            .map(i -> new ItemResponse(i.getId(), productId, i.getQuantity())).toList();
    }

    private Product get(Long id) {
        return products.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getProductName(), p.getCreatedBy(), p.getCreatedOn(),
            p.getModifiedBy(), p.getModifiedOn());
    }
}
