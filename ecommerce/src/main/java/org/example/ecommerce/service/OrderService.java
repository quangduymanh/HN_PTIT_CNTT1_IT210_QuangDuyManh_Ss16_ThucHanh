package org.example.ecommerce.service;


import lombok.RequiredArgsConstructor;
import org.example.ecommerce.dto.CartItem;
import org.example.ecommerce.dto.CheckoutForm;
import org.example.ecommerce.exception.OutOfStockException;
import org.example.ecommerce.model.Order;
import org.example.ecommerce.model.OrderDetail;
import org.example.ecommerce.model.Product;
import org.example.ecommerce.repository.OrderRepository;
import org.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional(rollbackFor = Exception.class)
    public Order placeOrder(CheckoutForm form, Collection<CartItem> cartItems) {
        Order order = Order.builder()
                .customerName(form.getCustomerName())
                .email(form.getEmail())
                .phone(form.getPhone())
                .address(form.getAddress())
                .orderDate(LocalDateTime.now())
                .status("CONFIRMED")
                .totalAmount(BigDecimal.ZERO)
                .build();
        orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : cartItems) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

            if (product.getStock() < item.getQuantity()) {
                throw new OutOfStockException(
                        "Sản phẩm " + product.getName() + " không đủ số lượng");
            }

            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);

            OrderDetail detail = OrderDetail.builder()
                    .order(order)
                    .product(product)
                    .quantity(item.getQuantity())
                    .price(product.getPrice())
                    .build();
            order.getOrderDetails().add(detail);

            total = total.add(product.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        order.setTotalAmount(total);
        return orderRepository.save(order);
    }
}
