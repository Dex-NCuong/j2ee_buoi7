package com.example.ktgiuaki.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CourseDto {

    @NotBlank(message = "Tên học phần là bắt buộc")
    private String name;

    private String image;

    @NotNull(message = "Số tín chỉ là bắt buộc")
    @Positive(message = "Số tín chỉ phải lớn hơn 0")
    private Integer credits;

    @NotBlank(message = "Giảng viên là bắt buộc")
    private String lecturer;

    private Long categoryId;

    public CourseDto() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public String getLecturer() { return lecturer; }
    public void setLecturer(String lecturer) { this.lecturer = lecturer; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}
