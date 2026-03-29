package com.example.BT05_2280602731_NguyenThiHuongSen.repository;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = {"orderDetails", "orderDetails.book"})
    List<Order> findByUsernameOrderByIdDesc(String username);

    @EntityGraph(attributePaths = {"orderDetails", "orderDetails.book"})
    List<Order> findAllByOrderByIdDesc();
}