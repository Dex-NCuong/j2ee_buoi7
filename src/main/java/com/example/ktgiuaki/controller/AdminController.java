package com.example.ktgiuaki.controller;

import com.example.ktgiuaki.dto.CourseDto;
import com.example.ktgiuaki.entity.Course;
import com.example.ktgiuaki.repository.CategoryRepository;
import com.example.ktgiuaki.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CourseService courseService;
    private final CategoryRepository categoryRepository;

    public AdminController(CourseService courseService, CategoryRepository categoryRepository) {
        this.courseService = courseService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public String dashboard() {
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses")
    public String listCourses(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "") String keyword,
                              Model model) {
        model.addAttribute("coursePage", courseService.getCourses(page, 10, keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);
        return "admin/course-list";
    }

    @GetMapping("/courses/new")
    public String newCourseForm(Model model) {
        model.addAttribute("courseDto", new CourseDto());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @PostMapping("/courses/new")
    public String createCourse(@Valid @ModelAttribute("courseDto") CourseDto dto,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "admin/course-form";
        }
        courseService.create(dto);
        redirectAttributes.addFlashAttribute("success", "Học phần đã được tạo thành công!");
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses/edit/{id}")
    public String editCourseForm(@PathVariable Long id, Model model) {
        Course course = courseService.findById(id);
        CourseDto dto = new CourseDto();
        dto.setName(course.getName());
        dto.setCredits(course.getCredits());
        dto.setLecturer(course.getLecturer());
        dto.setImage(course.getImage());
        dto.setCategoryId(course.getCategory() != null ? course.getCategory().getId() : null);
        model.addAttribute("courseDto", dto);
        model.addAttribute("courseId", id);
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @PostMapping("/courses/edit/{id}")
    public String updateCourse(@PathVariable Long id,
                               @Valid @ModelAttribute("courseDto") CourseDto dto,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            model.addAttribute("courseId", id);
            return "admin/course-form";
        }
        courseService.update(id, dto);
        redirectAttributes.addFlashAttribute("success", "Học phần đã được cập nhật!");
        return "redirect:/admin/courses";
    }

    @PostMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        courseService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Học phần đã được xóa!");
        return "redirect:/admin/courses";
    }
}
