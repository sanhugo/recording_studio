package ru.booking.recordingstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.booking.recordingstudio.entity.Point;
import ru.booking.recordingstudio.entity.PointType;

import java.util.List;

public interface PointRepository extends JpaRepository<Point, Long> {
    List<Point> findByPointType(PointType pointType);
    Point findById(long pointId);
}
