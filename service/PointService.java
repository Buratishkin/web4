package org.example.web4.back.service;

import jakarta.transaction.Transactional;
import org.example.web4.back.dto.Point;
import org.example.web4.back.entity.PointEntity;
import org.example.web4.back.entity.UserEntity;
import org.example.web4.back.repository.PointRepository;
import org.example.web4.back.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PointService {
    PointRepository pointRepository;
    UserRepository userRepository;
    public PointService(PointRepository pointRepository, UserRepository userRepository) {
        this.pointRepository = pointRepository;
        this.userRepository = userRepository;
    }
    public void addPoint(Point point){
        UserEntity user = userRepository.findById(point.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found: " + point.getUserId()));

        PointEntity pointEntity = new PointEntity(point.getX(), point.getY(), point.getR(), point.isHit(), point.getWorkTime(), point.getNowTime(), point.getPhoto(), user);
        pointRepository.save(pointEntity);
    }

    public List<PointEntity> getPoints(int userId){
        return pointRepository.findAllByUserId(userId);
    }

    @Transactional
    public void clearPoints(int userId){
        pointRepository.deleteByUserId(userId);
    }
}
