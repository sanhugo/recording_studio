package ru.booking.recordingstudio.pojo;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CalendarEvent {
    private String id;
    private String title;
    private LocalDateTime start;
    private LocalDateTime end;
}
