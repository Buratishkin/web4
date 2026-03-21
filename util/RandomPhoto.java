package org.example.web4.back.util;

import java.util.Random;

public class RandomPhoto {
    public static String getRandomPhoto(boolean isHit){
        String rarity;
        Random random = new Random();
        int n = random.nextInt(100) + 1;
        if (n <= 50) rarity = "common";
        else if (n <= 75) rarity = "rare";
        else if (n <= 90) rarity = "epic";
        else rarity = "legendary";
        if (isHit){
            return "hit." + rarity;
        } else {
            return "miss." + rarity;
        }
    }
}
