package com.example.demo.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class UserDTO {
    @NotEmpty
    @Size(min = 4, message = "Username Should be atleast 4 Characters long")
    private String userName;
    @Email(message = "Enter a Email in Valid Email Format")
    private String email;
    @Size(min = 8, message = "Password must be atleast 8 Characters long")
    private String password;

}
