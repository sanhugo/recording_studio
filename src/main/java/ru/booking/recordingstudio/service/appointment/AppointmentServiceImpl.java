package ru.booking.recordingstudio.service.appointment;
import org.springframework.stereotype.Service;
import ru.booking.recordingstudio.dto.TimeCheckDto;
import ru.booking.recordingstudio.entity.Appointment;
import ru.booking.recordingstudio.entity.Point;
import ru.booking.recordingstudio.entity.PointType;
import ru.booking.recordingstudio.repository.AppointmentRepository;
import ru.booking.recordingstudio.repository.PointRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService{
    private final AppointmentRepository appointmentRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public void saveAppointment(Appointment appointment) {
        appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> findIntersectingAppointments(Point point, LocalDateTime startTime, LocalDateTime endTime) {
        return appointmentRepository.findIntersectingAppointments(point, startTime, endTime);
    }

    @Override
    public List<Appointment> findAppointmentsByPointId(Long pointId) {
        return appointmentRepository.findByPointId(pointId);
    }

    @Override
    public List<Appointment> findAppointmentsByUserId(Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    @Override
    public TimeCheckDto findNearestAvailableTime(Point point, LocalDateTime startTime, LocalDateTime endTime) {
        List<Appointment> conflictingAppointments = findIntersectingAppointments(point, startTime, endTime);
        Duration appointmentDuration  = Duration.between(startTime, endTime);
        for (Appointment conflictingAppointment : conflictingAppointments) {
            LocalDateTime potentialStartTime = conflictingAppointment.getEndTime().plusMinutes(1);
            LocalDateTime potentialEndTime = potentialStartTime.plusMinutes(appointmentDuration.toMinutes());
            if (findIntersectingAppointments(point, potentialStartTime, potentialEndTime).isEmpty()) {
                return new TimeCheckDto(potentialStartTime.toString(), potentialEndTime.toString(), point.getId());
            }
        }
        return null;
    }


}
