package org.example.web4.back.controller;

import jakarta.validation.Valid;
import org.example.web4.back.dto.Point;
import org.example.web4.back.entity.PointEntity;
import org.example.web4.back.service.PointService;
import org.example.web4.back.util.AreaChecker;
import org.example.web4.back.util.RandomPhoto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/point")
public class UserController {
    PointService pointService;

    public UserController(PointService pointService){
        this.pointService = pointService;
    }
    @PostMapping("/add")
    public Point addPoint(@RequestBody @Valid Point point, @CookieValue("userId") int userId){
        int id = pointService.getPoints(userId).size();
        boolean isHit = AreaChecker.checkArea(point.getX(), point.getY(), point.getR());
        point.setId(id);
        point.setHit(isHit);
        point.setUserId(userId);
        point.setPhoto(RandomPhoto.getRandomPhoto(isHit));
        pointService.addPoint(point);
        return point;
    }

    @GetMapping("/getPoints")
    public List<Point> getPoints(@CookieValue("userId") int userId){

        List<PointEntity> entities = pointService.getPoints(userId);
        List<Point> result = new ArrayList<>();

        for (int point = 0; point < entities.size(); point++) {
            PointEntity p = entities.get(point);

            result.add(new Point(
                    point +1,
                    p.getX(),
                    p.getY(),
                    p.getR(),
                    p.getIsHit(),
                    p.getWorkTime(),
                    p.getNowTime()
            ));
        }

        return result;
    }

    @GetMapping("/get")
    public Point getPoint(@RequestParam int localId, @CookieValue("userId") int userId){
        List<PointEntity> points = pointService.getPoints(userId);
        if (localId-1 < 0 || localId-1 >= points.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Point not found");
        }

        PointEntity p = points.get(localId-1);
        return new Point(localId,
                         p.getX(),
                         p.getY(),
                         p.getR(),
                         p.getIsHit(),
                         p.getWorkTime(),
                         p.getNowTime());
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearPoints(@CookieValue("userId") int userId) {
        pointService.clearPoints(userId);
        return ResponseEntity.noContent().build();
    }
}
