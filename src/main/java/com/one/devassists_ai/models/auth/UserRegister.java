package com.one.devassists_ai.models.auth;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegister {
    @NotEmpty( message = "name must be required")
    private String name;
    @NotEmpty(message = "email must be required")
    private String email;
    @NotEmpty(message = "password must be required")
    private String password;
}
