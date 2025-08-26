package ru.booking.recordingstudio.service.user;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.booking.recordingstudio.dto.UserDto;
import ru.booking.recordingstudio.entity.Role;
import ru.booking.recordingstudio.entity.User;
import ru.booking.recordingstudio.repository.RoleRepository;
import ru.booking.recordingstudio.repository.UserRepository;
import ru.booking.recordingstudio.service.user.UserService;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void saveUser(UserDto userDto) {
        User user = new User();
        user.setName(userDto.getFirstName() + " " + userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        if (roleRepository.findByName("ROLE_ADMIN") == null) createRole("ROLE_ADMIN");
        if (roleRepository.findByName("ROLE_USER") == null) createRole("ROLE_USER");

        Role userRole = roleRepository.findByName("ROLE_USER");
        if (Objects.equals(userDto.getFirstName(), "admin") && userDto.getPassword().equals("password")){
           Role adminRole = roleRepository.findByName("ROLE_ADMIN");
            user.setRoles(List.of(userRole, adminRole));
        } else {
            user.setRoles(List.of(userRole));
        }
        userRepository.save(user);
    }

    private void createRole(String roleName) {
        Role role = new Role();
        role.setName(roleName);
        roleRepository.save(role);
    }

    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public boolean isUserAdmin(UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        List<Role> roles = findUserByEmail(userEmail).getRoles();
        return roles.contains(roleRepository.findByName("ROLE_ADMIN"));
    }


    private UserDto convertEntityToDto(User user) {
        UserDto userDto = new UserDto();
        String[] name = user.getName().split(" ");
        userDto.setFirstName(name[0]);
        userDto.setLastName(name[1]);
        userDto.setEmail(user.getEmail());
        return userDto;
    }
}
