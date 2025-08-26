package ru.booking.recordingstudio.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.booking.recordingstudio.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}