package ru.booking.recordingstudio.service.user;

import org.springframework.security.core.userdetails.UserDetails;
import ru.booking.recordingstudio.dto.UserDto;
import ru.booking.recordingstudio.entity.User;

import java.util.List;

public interface UserService {
    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    boolean isUserAdmin(UserDetails userDetails);
}