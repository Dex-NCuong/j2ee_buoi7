package com.example.ktgiuaki.service;

import com.example.ktgiuaki.dto.CourseDto;
import com.example.ktgiuaki.entity.Category;
import com.example.ktgiuaki.entity.Course;
import com.example.ktgiuaki.repository.CategoryRepository;
import com.example.ktgiuaki.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;

    public CourseService(CourseRepository courseRepository, CategoryRepository categoryRepository) {
        this.courseRepository = courseRepository;
        this.categoryRepository = categoryRepository;
    }

    public Page<Course> getCourses(int page, int size, String keyword) {
        Pageable pageable = PageRequest.of(page, size);
        if (keyword != null && !keyword.trim().isEmpty()) {
            return courseRepository.searchByName(keyword.trim(), pageable);
        }
        return courseRepository.findAll(pageable);
    }

    public Course findById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Học phần không tìm thấy"));
    }

    @Transactional
    public Course create(CourseDto dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setImage(dto.getImage());
        course.setCredits(dto.getCredits());
        course.setLecturer(dto.getLecturer());
        course.setCategory(resolveCategory(dto.getCategoryId()));
        return courseRepository.save(course);
    }

    @Transactional
    public Course update(Long id, CourseDto dto) {
        Course course = findById(id);
        course.setName(dto.getName());
        course.setCredits(dto.getCredits());
        course.setLecturer(dto.getLecturer());
        course.setCategory(resolveCategory(dto.getCategoryId()));
        if (dto.getImage() != null && !dto.getImage().isBlank()) {
            course.setImage(dto.getImage());
        }
        return courseRepository.save(course);
    }

    @Transactional
    public void delete(Long id) {
        courseRepository.deleteById(id);
    }

    private Category resolveCategory(Long categoryId) {
        if (categoryId == null) return null;
        return categoryRepository.findById(categoryId).orElse(null);
    }
}
