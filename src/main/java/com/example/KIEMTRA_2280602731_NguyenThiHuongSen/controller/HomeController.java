package com.example.KIEMTRA_2280602731_NguyenThiHuongSen.controller;

import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.entity.Course;
import com.example.KIEMTRA_2280602731_NguyenThiHuongSen.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final CourseService courseService;

    public HomeController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping({"/", "/home", "/courses"})
    public String home(@RequestParam(value = "keyword", defaultValue = "") String keyword,
                       @RequestParam(value = "page", defaultValue = "0") int page,
                       Model model) {

        Page<Course> coursePage = courseService.getAllCourses(keyword, page, 5);

        model.addAttribute("coursePage", coursePage);
        model.addAttribute("keyword", keyword);

        return "home";
    }
}