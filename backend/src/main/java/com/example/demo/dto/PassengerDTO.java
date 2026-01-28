package com.example.demo.dto;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class PassengerDTO {
    private Integer no;
    @NotBlank(message = "First name is required" )
    @Size(max = 20, message = "First name must not exceed 20 characters")
    @Pattern(regexp = "^[A-Z][a-z]+$", message = "First name must start with uppercase followed by lowercase letters")
    private String firstName;
    @NotBlank(message = "Last name is required")
    @Size(max = 20, message = "Last name must not exceed 20 characters")
    @Pattern(regexp = "^[A-Z][a-z]+$", message = "Last name must start with uppercase followed by lowercase letters")
    private String lastName;
    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(Male|Female|Unknown)$", message = "Gender must be Male, Female, or Unknown")
    private String gender;
    @NotBlank(message = "Date of birth is required")
    private String dob;
    @NotBlank(message = "Nationality is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Nationality must be in uppercase letters")
    private String nationality;
}