package org.example.web4.back.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "points")
public class PointEntity {
    public PointEntity(){}
    public PointEntity(int x, double y, int r, boolean isHit, double workTime, String nowTime,String photo, UserEntity user){
        this.x = x;
        this.y = y;
        this.r = r;
        this.isHit = isHit;
        this.nowTime = nowTime;
        this.workTime = workTime;
        this.photo = photo;
        this.user = user;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false) private int x;
    @Column(nullable = false) private double y;
    @Column(nullable = false) private int r;
    @Column(nullable = false) private boolean isHit;
    @Column(nullable = false) private String nowTime;
    @Column(nullable = false) private double workTime;
    @Column(nullable = false) private String photo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "userId", nullable = false)
    private UserEntity user;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getR() {
        return r;
    }

    public void setR(int r) {
        this.r = r;
    }

    public String getNowTime() {
        return nowTime;
    }

    public void setNowTime(String nowTime) {
        this.nowTime = nowTime;
    }

    public double getWorkTime() {
        return workTime;
    }

    public void setWorkTime(double workTime) {
        this.workTime = workTime;
    }

    public boolean getIsHit() {
        return isHit;
    }

    public void setIsHit(boolean hit) {
        isHit = hit;
    }


}
