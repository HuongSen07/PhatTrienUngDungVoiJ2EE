package com.example.BT05_2280602731_NguyenThiHuongSen.repository;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByUsername(String username);
}