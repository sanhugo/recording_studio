package ru.booking.recordingstudio.service.point;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.booking.recordingstudio.entity.Point;
import ru.booking.recordingstudio.entity.PointType;
import ru.booking.recordingstudio.repository.PointRepository;

import java.util.List;

@Service
public class PointServiceImpl implements PointService{

    @Autowired
    private PointRepository pointRepository;

    @Override
    public void addPoint(Point point) {
        pointRepository.save(point);
    }

    @Override
    public List<Point> getAllPoints() {
        return pointRepository.findAll();
    }

    @Override
    public List<Point> findPointsByType(PointType type) {
        return pointRepository.findByPointType(type);
    }

    @Override
    public Point findPointById(long pointId) {
        return pointRepository.findById(pointId);
    }
}
