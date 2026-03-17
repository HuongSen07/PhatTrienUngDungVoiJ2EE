package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
}