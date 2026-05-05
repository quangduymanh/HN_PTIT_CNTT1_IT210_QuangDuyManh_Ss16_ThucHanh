package org.example.ecommerce.service;


import lombok.RequiredArgsConstructor;
import org.example.ecommerce.repository.OrderDetailRepository;
import org.example.ecommerce.repository.OrderRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public BigDecimal getTotalRevenue() {
        BigDecimal r = orderRepository.getTotalRevenue();
        return r != null ? r : BigDecimal.ZERO;
    }

    public List<Object[]> getTop5Products() {
        return orderDetailRepository.findTopSellingProducts(PageRequest.of(0, 5));
    }
}
