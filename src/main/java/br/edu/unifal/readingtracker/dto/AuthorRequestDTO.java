package br.edu.unifal.readingtracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AuthorRequestDTO {

    @NotBlank(message = "Author name is required")
    private String name;

    @NotNull(message = "Country ID is required")
    private Long countryId;

    public AuthorRequestDTO() {
    }

    public AuthorRequestDTO(String name, Long countryId) {
        this.name = name;
        this.countryId = countryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }
}