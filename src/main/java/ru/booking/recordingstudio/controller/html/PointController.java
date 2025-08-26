package ru.booking.recordingstudio.controller.html;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.booking.recordingstudio.entity.Point;
import ru.booking.recordingstudio.entity.PointType;
import ru.booking.recordingstudio.service.point.PointService;

import java.util.List;

@Controller
public class PointController {

    @Autowired
    private PointService pointService;

    @GetMapping("/admin/points/new")
    public String showPointForm(Model model) {
        model.addAttribute("point", new Point());
        model.addAttribute("pointTypes", PointType.values());
        return "addPoint";
    }

    @PostMapping("/admin/points/new")
    public String addPoint(@ModelAttribute("point") Point point) {
        pointService.addPoint(point);
        return "redirect:/admin/points";
    }

    @GetMapping("/admin/points")
    public String showAllPoints(Model model) {
        List<Point> points = pointService.getAllPoints();
        model.addAttribute("points", points);
        return "allPoints";
    }

}