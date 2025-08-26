package ru.booking.recordingstudio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TimeCheckDto {
    private String startTime;
    private String endTime;
    private Long pointId;
}
