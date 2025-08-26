package ru.booking.recordingstudio.controller.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.booking.recordingstudio.dto.GetPointInfoDto;
import ru.booking.recordingstudio.dto.PointDto;
import ru.booking.recordingstudio.dto.TimeCheckDto;
import ru.booking.recordingstudio.entity.Appointment;
import ru.booking.recordingstudio.entity.Point;
import ru.booking.recordingstudio.entity.PointType;
import ru.booking.recordingstudio.pojo.CalendarEvent;
import ru.booking.recordingstudio.service.appointment.AppointmentService;
import ru.booking.recordingstudio.service.point.PointService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class AppointmentRestController {

    @Autowired
    private final PointService pointService;

    @Autowired
    private final AppointmentService appointmentService;


    public AppointmentRestController(PointService pointService, AppointmentService appointmentService) {
        this.pointService = pointService;
        this.appointmentService = appointmentService;
    }


    @GetMapping("/appointment/api/points/load")
    public List<PointDto> loadPoints(@RequestParam("appointmentType") String appointmentType) {
        List<Point> points = pointService.findPointsByType(PointType.valueOf(appointmentType));
        return points.stream()
                .map(PointDto::new)
                .collect(Collectors.toList());
    }

    @PostMapping("/appointment/api/time/check")
    public ResponseEntity<?> checkTime(@RequestBody TimeCheckDto request) {
        LocalDateTime startTime = LocalDateTime.parse(request.getStartTime());
        LocalDateTime endTime = LocalDateTime.parse(request.getEndTime());
        Long pointId = request.getPointId();

        Point point = pointService.findPointById(pointId);
        if (point == null) {
            return ResponseEntity.badRequest().body("Invalid point ID");
        }

        List<Appointment> conflictingAppointments = appointmentService.findIntersectingAppointments(point, startTime, endTime);
        if (conflictingAppointments.isEmpty()) {
            return ResponseEntity.ok().body("{\"status\": \"ok\"}");
        } else {
            return ResponseEntity.ok().body("{\"status\": \"not ok\"}");
        }
    }

    @PostMapping("/appointment/api/time/suggest")
    public ResponseEntity<?> suggestNearestTime(@RequestBody TimeCheckDto request) {
        LocalDateTime startTime = LocalDateTime.parse(request.getStartTime());
        LocalDateTime endTime = LocalDateTime.parse(request.getEndTime());
        Long pointId = request.getPointId();

        Point point = pointService.findPointById(pointId);
        if (point == null) {
            return ResponseEntity.badRequest().body("Invalid point ID");
        }

        TimeCheckDto suggestedTime = appointmentService.findNearestAvailableTime(point, startTime, endTime);
        if (suggestedTime != null) {
            String suggestedTimeJson = "{\"startTime\": \"" + suggestedTime.getStartTime() + "\", \"endTime\": \"" + suggestedTime.getEndTime() + "\", \"pointId\": " + suggestedTime.getPointId() + "}";
            return ResponseEntity.ok().body(suggestedTimeJson);
        } else {
            return ResponseEntity.ok().body(null);
        }
    }

    @PostMapping("/appointment/api/get/")
    public ResponseEntity<List<CalendarEvent>> getAppointmentsByPoint(@RequestBody GetPointInfoDto pointInfoRequest) {
        List<Appointment> appointments = appointmentService.findAppointmentsByPointId(pointInfoRequest.getPointId());
        List<CalendarEvent> calendarEvents = new ArrayList<>();
        for (Appointment appointment : appointments) {
            CalendarEvent event = new CalendarEvent();
            event.setId(appointment.getId().toString());
            event.setTitle(appointment.getUser().getName());
            event.setStart(appointment.getStartTime());
            event.setEnd(appointment.getEndTime());
            calendarEvents.add(event);
        }
        return ResponseEntity.ok(calendarEvents);
    }

}
