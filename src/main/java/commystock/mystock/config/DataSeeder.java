package commystock.mystock.config;

import commystock.mystock.user.UserRepository;
import commystock.mystock.user.entity.Role;
import commystock.mystock.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("manager@mystock.com")) {
            User manager = User.builder()
                    .name("Admin Manager")
                    .email("manager@mystock.com")
                    .passwordHash(passwordEncoder.encode("password123"))
                    .role(Role.MANAGER)
                    .active(true)
                    .build();
            userRepository.save(manager);
            System.out.println(">>> Akun default MANAGER berhasil dibuat: manager@mystock.com / password123");
        }
    }
}