package com.example.ktgiuaki.service;

import com.example.ktgiuaki.dto.RegisterDto;
import com.example.ktgiuaki.entity.Role;
import com.example.ktgiuaki.entity.Student;
import com.example.ktgiuaki.repository.RoleRepository;
import com.example.ktgiuaki.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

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

    @Transactional
    public Student register(RegisterDto dto) {
        if (studentRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username đã tồn tại");
        }
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng");
        }

        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseThrow(() -> new RuntimeException("Role STUDENT không tìm thấy"));

        Student student = new Student();
        student.setUsername(dto.getUsername());
        student.setPassword(passwordEncoder.encode(dto.getPassword()));
        student.setEmail(dto.getEmail());
        Set<Role> roles = new HashSet<>();
        roles.add(studentRole);
        student.setRoles(roles);

        return studentRepository.save(student);
    }

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    @Transactional
    public Student findOrCreateGoogleUser(String email, String name) {
        return studentRepository.findByEmail(email).orElseGet(() -> {
            Role studentRole = roleRepository.findByName("STUDENT")
                    .orElseThrow(() -> new RuntimeException("Role STUDENT không tìm thấy"));

            String username = (name != null)
                    ? name.replace(" ", "_").toLowerCase() + "_" + System.currentTimeMillis()
                    : email.split("@")[0] + "_" + System.currentTimeMillis();

            Student student = new Student();
            student.setUsername(username);
            student.setPassword(passwordEncoder.encode("oauth2_" + System.currentTimeMillis()));
            student.setEmail(email);
            Set<Role> roles = new HashSet<>();
            roles.add(studentRole);
            student.setRoles(roles);
            return studentRepository.save(student);
        });
    }
}
