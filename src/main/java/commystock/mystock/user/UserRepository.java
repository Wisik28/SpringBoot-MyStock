package commystock.mystock.user;

import commystock.mystock.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

// method yang disediakan olehJpaRepository sudah mencakup CRUD
// kelas ini digunakan untuk akses akun user ke database dan dilihat berdasarkan email yang sudah terdaftar
// method yang digunakan merupakan method abstrak yang meniru perilaku dari kelas induknya
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email); //cek apakah email user ada, jika ada maka return true
}