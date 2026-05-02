package com.alphaCoder.pranshu.springBootWebTutorial.dto;


import com.alphaCoder.pranshu.springBootWebTutorial.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Valid name required")
    private String name;

    @Email(message = "Not a valid email")
    @NotBlank(message = "Email is required")
    private String email;

    @Min(value = 18, message = "Employee age cannot be less than 18")
    @Max(value = 80, message = "Employee Age cannot be more than 80")
    private String age;

    @PastOrPresent(message = "Date of joining should be part or present")
    private LocalDate dateOfJoining;

    @NotBlank
    @EmployeeRoleValidation
    private String role;

    @AssertTrue(message = "Employee must be active")
    private boolean active;
}
