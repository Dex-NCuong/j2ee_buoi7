package com.example.ktgiuaki.repository;

import com.example.ktgiuaki.entity.Course;
import com.example.ktgiuaki.entity.Enrollment;
import com.example.ktgiuaki.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudent(Student student);

    boolean existsByStudentAndCourse(Student student, Course course);

    java.util.Optional<Enrollment> findByStudentAndCourse(Student student, Course course);

    @Query("SELECT e FROM Enrollment e JOIN FETCH e.course WHERE e.student = :student")
    List<Enrollment> findByStudentWithCourse(@Param("student") Student student);
}
