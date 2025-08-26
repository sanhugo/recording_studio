package ru.booking.recordingstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.booking.recordingstudio.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}