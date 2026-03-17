package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.service;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Role;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Student;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.RoleRepository;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerStudent(String username, String password, String email) {
        if (studentRepository.existsByUsername(username)) {
            throw new RuntimeException("Username đã tồn tại");
        }

        if (studentRepository.existsByEmail(email)) {
            throw new RuntimeException("Email đã tồn tại");
        }

        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseThrow(() -> new RuntimeException("Không tìm thấy role STUDENT"));

        Student student = new Student();
        student.setUsername(username);
        student.setPassword(passwordEncoder.encode(password));
        student.setEmail(email);
        student.getRoles().add(studentRole);

        studentRepository.save(student);
    }

    public Student findByUsername(String username) {
        return studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));
    }

    public Student findByEmail(String email) {
        return studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy email"));
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }
}