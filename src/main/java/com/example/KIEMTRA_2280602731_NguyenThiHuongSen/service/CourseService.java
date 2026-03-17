package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.service;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Course;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.CourseRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Page<Course> getAllCourses(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        if (keyword != null && !keyword.trim().isEmpty()) {
            return courseRepository.findByNameContainingIgnoreCase(keyword, pageable);
        }

        return courseRepository.findAll(pageable);
    }

    public List<Course> getAllCoursesNoPaging() {
        return courseRepository.findAll();
    }

    public Course getById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy course"));
    }

    public Course save(Course course) {
        return courseRepository.save(course);
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}