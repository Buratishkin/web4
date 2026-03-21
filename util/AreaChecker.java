package org.example.web4.back.util;

public class AreaChecker {
    public static boolean checkArea(int x, double y, int r){
        if (x >= -r/2 && x <= 0 && y >= 0 && y <= r){
            return true;
        }

        if (x <= 0 && y <= 0 && y >= -x - r && y >= -r){
            return true;
        }

        if (x >= 0 && y <= 0 && x*x + y*y <= r*r || y == Math.abs(0.01) && r == Math.abs(x)){
            return true;
        }

        return false;
    }
}
