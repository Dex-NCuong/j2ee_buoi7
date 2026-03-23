package com.example.ktgiuaki.controller;

import com.example.ktgiuaki.entity.Course;
import com.example.ktgiuaki.service.CourseService;
import com.example.ktgiuaki.service.EnrollmentService;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;

@Controller
public class HomeController {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    public HomeController(CourseService courseService, EnrollmentService enrollmentService) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "") String keyword,
                       Authentication authentication,
                       Model model) {

        Page<Course> coursePage = courseService.getCourses(page, 5, keyword);
        model.addAttribute("coursePage", coursePage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);

        if (authentication != null && authentication.isAuthenticated()) {
            boolean isStudent = authentication.getAuthorities()
                    .contains(new SimpleGrantedAuthority("ROLE_STUDENT"));
            if (isStudent) {
                String username = resolveUsername(authentication);
                Set<Long> enrolledIds = enrollmentService.getEnrolledCourseIds(username);
                model.addAttribute("enrolledIds", enrolledIds);
            }
        }

        return "home";
    }

    @GetMapping("/courses")
    public String courses(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "") String keyword,
                          Authentication authentication,
                          Model model) {
        return home(page, keyword, authentication, model);
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/access-denied";
    }

    private String resolveUsername(Authentication auth) {
        if (auth instanceof OAuth2AuthenticationToken oauthToken) {
            String email = oauthToken.getPrincipal().getAttribute("email");
            return email != null ? email : auth.getName();
        }
        return auth.getName();
    }
}
