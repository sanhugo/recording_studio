package ru.booking.recordingstudio.controller.html;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.booking.recordingstudio.entity.Appointment;
import ru.booking.recordingstudio.service.appointment.AppointmentService;
import ru.booking.recordingstudio.service.user.UserService;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private final UserService userService;

    @Autowired
    private final AppointmentService appointmentService;

    public UserController(UserService userService, AppointmentService appointmentService) {
        this.userService = userService;
        this.appointmentService = appointmentService;
    }

    @GetMapping("/me/appointments")
    public String showUserAppointments(@AuthenticationPrincipal UserDetails userDetails, Model model){
        String userEmail = userDetails.getUsername();
        Long userId = userService.findUserByEmail(userEmail).getId();
        List<Appointment> appointments = appointmentService.findAppointmentsByUserId(userId);
        model.addAttribute("appointments", appointments);
        return "myAppointments";
    }
}
