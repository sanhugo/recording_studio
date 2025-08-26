package ru.booking.recordingstudio.controller.html;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.booking.recordingstudio.entity.Appointment;
import ru.booking.recordingstudio.service.appointment.AppointmentService;
import ru.booking.recordingstudio.service.point.PointService;
import ru.booking.recordingstudio.service.user.UserService;


@Controller
public class AppointmentController {

    @Autowired
    private final AppointmentService appointmentService;

    @Autowired
    private final UserService userService;

    @Autowired
    private final PointService pointService;

    public AppointmentController(AppointmentService appointmentService, UserService userService, PointService pointService) {
        this.appointmentService = appointmentService;
        this.userService = userService;
        this.pointService = pointService;
    }

    @GetMapping("/appointment/new")
    public String showAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "newAppointment";
    }

    @PostMapping("/appointment/create")
    public String createAppointment(@ModelAttribute("appointment") Appointment appointment) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String userName = ((UserDetails)principal).getUsername();
        appointment.setUser(userService.findUserByEmail(userName));
        appointmentService.saveAppointment(appointment);
        return "redirect:/appointment/new";
    }


    @GetMapping("/admin/appointments")
    public String showAppointments(Model model) {
        // Load points for dropdown
        model.addAttribute("points", pointService.getAllPoints());
        return "appointments";
    }
}
