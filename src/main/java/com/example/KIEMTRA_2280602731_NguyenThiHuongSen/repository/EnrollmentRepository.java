package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Course;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Enrollment;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentAndCourse(Student student, Course course);
    List<Enrollment> findByStudent(Student student);
}