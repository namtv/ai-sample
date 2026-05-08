package com.example.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

    @NotBlank(message = "First name không được để trống")
    @Size(min = 2, max = 50, message = "First name phải từ 2 đến 50 ký tự")
    private String firstName;

    @NotBlank(message = "Last name không được để trống")
    @Size(min = 2, max = 50, message = "Last name phải từ 2 đến 50 ký tự")
    private String lastName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email phải hợp lệ")
    private String email;

    @NotBlank(message = "Position không được để trống")
    @Size(min = 2, max = 100, message = "Position phải từ 2 đến 100 ký tự")
    private String position;

    @NotNull(message = "Salary không được để trống")
    @Positive(message = "Salary phải là số dương")
    private Double salary;
}

