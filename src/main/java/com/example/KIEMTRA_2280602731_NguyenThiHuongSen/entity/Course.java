package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String image;

    @Column(nullable = false)
    private Integer credits;

    @Column(nullable = false)
    private String lecturer;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Course() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public Integer getCredits() {
        return credits;
    }

    public String getLecturer() {
        return lecturer;
    }

    public Category getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public void setLecturer(String lecturer) {
        this.lecturer = lecturer;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}