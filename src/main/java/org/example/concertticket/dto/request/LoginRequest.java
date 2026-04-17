package org.example.concertticket.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {
    @Email(message = "Enter the valid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password can not be empty")
    private String password;
}
