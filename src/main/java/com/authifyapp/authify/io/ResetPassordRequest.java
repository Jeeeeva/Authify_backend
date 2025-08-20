package com.authifyapp.authify.io;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResetPassordRequest {

    @NotBlank(message = "Password is Required")
    private String newPassword;
    @NotBlank(message = "Otp is Required")
    private String otp;
    @NotBlank(message = "Email is Required")
    private String email;

}
