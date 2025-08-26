package ru.booking.recordingstudio.dto;

import lombok.*;
import ru.booking.recordingstudio.entity.Point;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PointDto {
    private Long id;
    private String address;

    public PointDto(Point point) {
        this.id = point.getId();
        this.address = point.getAddress();
    }
}
