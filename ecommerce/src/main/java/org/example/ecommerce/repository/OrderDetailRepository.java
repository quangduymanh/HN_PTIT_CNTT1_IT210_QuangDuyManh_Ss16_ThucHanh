package org.example.ecommerce.repository;

import org.example.ecommerce.model.OrderDetail;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    @Query("SELECT od.product.id, od.product.name, SUM(od.quantity) AS total " +
           "FROM OrderDetail od " +
           "GROUP BY od.product.id, od.product.name " +
           "ORDER BY total DESC")
    List<Object[]> findTopSellingProducts(Pageable pageable);
}
