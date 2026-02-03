package com.pramodvaddiraju.user_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO {


    @NotBlank(message = "Name should not be null")
    private String name;

    @NotBlank(message = "Email should not be null")
    @Email(message = "Provide active email")
    private String email;

    @NotBlank(message = "Department cannot be blank")
    private String department;

    public UserRequestDTO(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
