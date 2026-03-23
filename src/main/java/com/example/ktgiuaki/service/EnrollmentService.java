package com.example.ktgiuaki.service;

import com.example.ktgiuaki.entity.Course;
import com.example.ktgiuaki.entity.Enrollment;
import com.example.ktgiuaki.entity.Student;
import com.example.ktgiuaki.repository.CourseRepository;
import com.example.ktgiuaki.repository.EnrollmentRepository;
import com.example.ktgiuaki.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

    @Transactional
    public Enrollment enroll(String username, Long courseId) {
        Student student = findStudent(username);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Học phần không tìm thấy"));

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new RuntimeException("Bạn đã đăng ký học phần này rồi!");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void unenroll(String username, Long courseId) {
        Student student = findStudent(username);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Học phần không tìm thấy"));

        Enrollment enrollment = enrollmentRepository.findByStudentAndCourse(student, course)
                .orElseThrow(() -> new RuntimeException("Bạn chưa đăng ký học phần này!"));

        enrollmentRepository.delete(enrollment);
    }

    public List<Enrollment> getMyCourses(String username) {
        Student student = findStudent(username);
        return enrollmentRepository.findByStudentWithCourse(student);
    }

    public Set<Long> getEnrolledCourseIds(String username) {
        Student student = studentRepository.findByUsername(username)
                .orElseGet(() -> studentRepository.findByEmail(username).orElse(null));
        if (student == null) return Set.of();
        return enrollmentRepository.findByStudent(student).stream()
                .map(e -> e.getCourse().getId())
                .collect(Collectors.toSet());
    }

    private Student findStudent(String username) {
        return studentRepository.findByUsername(username)
                .orElseGet(() -> studentRepository.findByEmail(username)
                        .orElseThrow(() -> new RuntimeException("Sinh viên không tìm thấy")));
    }
}
