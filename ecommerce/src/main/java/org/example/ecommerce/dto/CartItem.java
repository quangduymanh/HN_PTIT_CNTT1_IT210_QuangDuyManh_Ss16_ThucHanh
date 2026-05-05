package org.example.ecommerce.dto;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartItem implements Serializable {
    private Long productId;
    private String name;
    private String image;
    private BigDecimal price;
    private Integer quantity;

    public BigDecimal getSubtotal() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
