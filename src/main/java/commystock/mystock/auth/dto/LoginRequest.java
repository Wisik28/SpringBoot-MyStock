package commystock.mystock.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// request login
// membawa email dan password dari frontend untuk kemudian diperiiksa dan divalidasi (bentuk JSON) DTO
// jadi class ini menampung input email dan password dalam bentuk JSON untuk diverifikasi dengan database
public record LoginRequest (
    @NotBlank @Email String email,
    @NotBlank String password
){}