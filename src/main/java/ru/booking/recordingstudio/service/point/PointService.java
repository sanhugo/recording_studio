package ru.booking.recordingstudio.service.point;

import ru.booking.recordingstudio.entity.Point;
import ru.booking.recordingstudio.entity.PointType;

import java.util.List;

public interface PointService {
    void addPoint(Point point);
    List<Point> getAllPoints();
    List<Point> findPointsByType(PointType type);
    Point findPointById(long pointId);
}
