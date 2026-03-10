package com.example.BT05_2280602731_NguyenThiHuongSen.repository;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}