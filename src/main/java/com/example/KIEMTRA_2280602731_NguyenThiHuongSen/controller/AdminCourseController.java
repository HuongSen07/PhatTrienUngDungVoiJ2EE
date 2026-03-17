package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.controller;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Category;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Course;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.repository.CategoryRepository;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {

    private final CourseService courseService;
    private final CategoryRepository categoryRepository;

    public AdminCourseController(CourseService courseService,
                                 CategoryRepository categoryRepository) {
        this.courseService = courseService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public String courseList(Model model) {
        model.addAttribute("courses", courseService.getAllCoursesNoPaging());
        return "admin/course-list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course,
                             @RequestParam(value = "categoryId", required = false) Long categoryId) {

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId).orElse(null);
            course.setCategory(category);
        } else {
            course.setCategory(null);
        }

        courseService.save(course);
        return "redirect:/admin/courses";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseService.delete(id);
        return "redirect:/admin/courses";
    }
}