package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.service;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Course;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Enrollment;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Student;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.CourseRepository;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.EnrollmentRepository;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public void enroll(String username, Long courseId) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy student"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy course"));

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new RuntimeException("Bạn đã đăng ký học phần này rồi");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDateTime.now());

        enrollmentRepository.save(enrollment);
    }

    public List<Course> getMyCourses(String username) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy student"));

        return enrollmentRepository.findByStudent(student)
                .stream()
                .map(Enrollment::getCourse)
                .toList();
    }
}