package ru.booking.recordingstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.booking.recordingstudio.entity.Appointment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.booking.recordingstudio.entity.Point;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPointId(Long pointId);
    List<Appointment> findByUserId(Long userId);


    @Query("SELECT a FROM Appointment a " +
            "WHERE a.point = :point " +
            "AND ((a.startTime BETWEEN :startTime AND :endTime) OR " +
            "(a.endTime BETWEEN :startTime AND :endTime))")
    List<Appointment> findIntersectingAppointments(
            @Param("point") Point point,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

}