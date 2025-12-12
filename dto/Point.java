package org.example.web4.back.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.example.web4.back.util.AreaChecker;
import org.hibernate.validator.constraints.Range;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Point {
    @JsonProperty("id")
    private int id;
    @Range(min=-5, max=3)
    @JsonProperty("x")
    private int x;
    @Range(min=-3, max=3)
    @JsonProperty("y")
    private double y;
    @Range(min=-5, max=3)
    @JsonProperty("r")
    private int r;
    @JsonProperty("isHit")
    private boolean isHit;
    @JsonProperty("workTime")
    private double workTime;
    @JsonProperty("nowTime")
    private String nowTime;
    @JsonProperty("photo")
    private String photo;
    private int userId;

    public Point(
        int id,
        int x,
        double y,
        int r,
        boolean isHit,
        double workTime,
        String nowTime
    ) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.r = r;
        this.isHit = isHit;
        this.workTime = workTime;
        this.nowTime = nowTime;
    }

    @JsonCreator
    public Point(
            @JsonProperty("x") int x,
            @JsonProperty("y") double y,
            @JsonProperty("r") int r,
            @JsonProperty("workTime") long workTime
    ) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.workTime = (System.currentTimeMillis() - workTime) / 1_000_000_000_000.0;
        this.nowTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public int getR() {
        return r;
    }

    public void setR(int r) {
        this.r = r;
    }

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }

    public double getWorkTime() {
        return workTime;
    }

    public void setWorkTime(double workTime) {
        this.workTime = workTime;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getNowTime() {
        return nowTime;
    }

    public void setNowTime(String nowTime) {
        this.nowTime = nowTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
