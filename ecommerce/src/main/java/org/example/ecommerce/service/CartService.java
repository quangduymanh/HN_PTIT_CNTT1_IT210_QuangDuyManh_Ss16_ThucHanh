package org.example.ecommerce.service;

import org.example.ecommerce.dto.CartItem;
import org.example.ecommerce.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

@Service
@SessionScope
public class CartService implements Serializable {

    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public void add(Product product, int quantity) {
        CartItem existing = items.get(product.getId());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.put(product.getId(), CartItem.builder()
                    .productId(product.getId())
                    .name(product.getName())
                    .image(product.getImage())
                    .price(product.getPrice())
                    .quantity(quantity)
                    .build());
        }
    }

    public void update(Long productId, int quantity) {
        CartItem it = items.get(productId);
        if (it != null) {
            if (quantity <= 0) items.remove(productId);
            else it.setQuantity(quantity);
        }
    }

    public void remove(Long productId) { items.remove(productId); }
    public void clear() { items.clear(); }
    public Collection<CartItem> getItems() { return items.values(); }
    public int getItemCount() { return items.values().stream().mapToInt(CartItem::getQuantity).sum(); }

    public BigDecimal getTotal() {
        return items.values().stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
