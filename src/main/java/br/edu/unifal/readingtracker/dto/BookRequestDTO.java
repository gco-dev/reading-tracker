package br.edu.unifal.readingtracker.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BookRequestDTO {

    @NotBlank(message = "Book title is required")
    private String title;

    @NotNull(message = "Publication year is required")
    @Min(value = -5000, message = "Publication year must be -5000 (BC) or later")
    @Max(value = 2027, message = "Publication year cannot be in the future")
    private Integer publicationYear;

    @NotEmpty(message = "At least one author must be selected")
    private List<Long> authorIds;

    @NotEmpty(message = "At least one theme must be selected")
    private List<Long> themeIds;

    @Min(value = -5000, message = "Year read must be -5000 (BC) or later")
    @Max(value = 2027, message = "Year read cannot be in the future")
    private Integer yearRead;

    @Min(value = 0, message = "Minimum grade is 0.0")
    @Max(value = 10, message = "Maximum grade is 10.0")
    private Double grade;

    private String status;
    private Integer priority;

    public BookRequestDTO() {
    }

    public BookRequestDTO(
            String title,
            Integer publicationYear,
            List<Long> authorIds,
            List<Long> themeIds,
            String status,
            Integer yearRead,
            Double grade,
            Integer priority) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.authorIds = authorIds;
        this.themeIds = themeIds;
        this.status = status;
        this.yearRead = yearRead;
        this.grade = grade;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public List<Long> getAuthorIds() {
        return authorIds;
    }

    public void setAuthorIds(List<Long> authorIds) {
        this.authorIds = authorIds;
    }

    public List<Long> getThemeIds() {
        return themeIds;
    }

    public void setThemeIds(List<Long> themeIds) {
        this.themeIds = themeIds;
    }

    public Integer getYearRead() {
        return yearRead;
    }

    public void setYearRead(Integer yearRead) {
        this.yearRead = yearRead;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}