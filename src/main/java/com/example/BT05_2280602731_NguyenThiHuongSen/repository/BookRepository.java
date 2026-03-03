package com.example.BT05_2280602731_NguyenThiHuongSen.repository;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}