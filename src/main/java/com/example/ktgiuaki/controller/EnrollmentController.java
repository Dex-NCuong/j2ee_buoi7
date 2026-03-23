package com.example.ktgiuaki.controller;

import com.example.ktgiuaki.service.EnrollmentService;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/enroll/{courseId}")
    public String enroll(@PathVariable Long courseId,
                         Authentication authentication,
                         RedirectAttributes redirectAttributes) {
        try {
            String username = resolveUsername(authentication);
            enrollmentService.enroll(username, courseId);
            redirectAttributes.addFlashAttribute("success", "Đăng ký học phần thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/home";
    }

    @PostMapping("/unenroll/{courseId}")
    public String unenroll(@PathVariable Long courseId,
                           Authentication authentication,
                           RedirectAttributes redirectAttributes) {
        try {
            String username = resolveUsername(authentication);
            enrollmentService.unenroll(username, courseId);
            redirectAttributes.addFlashAttribute("success", "Hủy học phần thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/my-courses";
    }

    @GetMapping("/my-courses")
    public String myCourses(Authentication authentication, Model model) {
        String username = resolveUsername(authentication);
        model.addAttribute("enrollments", enrollmentService.getMyCourses(username));
        return "student/my-courses";
    }

    private String resolveUsername(Authentication auth) {
        if (auth instanceof OAuth2AuthenticationToken oauthToken) {
            String email = oauthToken.getPrincipal().getAttribute("email");
            return email != null ? email : auth.getName();
        }
        return auth.getName();
    }
}
