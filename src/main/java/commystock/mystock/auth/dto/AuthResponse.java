package commystock.mystock.auth.dto;

import commystock.mystock.user.entity.Role;
import java.util.UUID;

// semacam kartu akses yang nantinya diberikan ke server
// juga merupakan balasan atas request JSON dari LoginRequest.java
public record AuthResponse(
        String token,
        UUID userId,
        String name,
        String email,
        Role role
) {}