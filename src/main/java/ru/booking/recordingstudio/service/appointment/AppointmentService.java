package ru.booking.recordingstudio.service.appointment;

import org.springframework.data.repository.query.Param;
import ru.booking.recordingstudio.dto.TimeCheckDto;
import ru.booking.recordingstudio.entity.Appointment;
import ru.booking.recordingstudio.entity.Point;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {
    void saveAppointment(Appointment appointment);
    List<Appointment> findIntersectingAppointments(Point point, LocalDateTime startTime, LocalDateTime endTime);
    List<Appointment> findAppointmentsByPointId(Long pointId);
    List<Appointment> findAppointmentsByUserId(Long userId);
    TimeCheckDto findNearestAvailableTime(Point point, LocalDateTime startTime, LocalDateTime endTime);
}
