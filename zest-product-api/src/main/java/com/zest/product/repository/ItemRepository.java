package com.zest.product.repository;
import com.zest.product.entity.Item;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByProductId(Long productId);
}
