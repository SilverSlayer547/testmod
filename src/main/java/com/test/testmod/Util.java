package com.test.testmod;

import java.util.List;

public class Util {
    public static int mixColors(List<Integer> colors) {
        int totalRed = 0;
        int totalGreen = 0;
        int totalBlue = 0;

        for (int color : colors) {
            totalRed += (color >>> 16) & 0xFF;
            totalGreen += (color >>> 8) & 0xFF;
            totalBlue += color & 0xFF;
        }

        int finalRed = totalRed / colors.size();
        int finalGreen = totalGreen / colors.size();
        int finalBlue = totalBlue / colors.size();

        return (finalRed << 16) + (finalGreen << 8) + finalBlue;
    }

    public static int mixColorsWeighted(List<Integer> colors, List<Float> weights) {
        float totalRed = 0;
        float totalGreen = 0;
        float totalBlue = 0;

        float weightSum = 0;

        for (int i = 0; i < colors.size(); i++) {
            int color = colors.get(i);
            float weight = weights.get(i);

            totalRed += ((color >>> 16) & 0xFF) * weight;
            totalGreen += ((color >>> 8) & 0xFF) * weight;
            totalBlue += (color & 0xFF) * weight;

            weightSum += weight;
        }

        int finalRed = (int)(totalRed / weightSum);
        int finalGreen = (int)(totalGreen / weightSum);
        int finalBlue = (int)(totalBlue / weightSum);

        return (finalRed << 16) + (finalGreen << 8) + finalBlue;
    }

    public static int moveColorTowardsGray(int color, float amount) {
        int finalRed = (color >>> 16) & 0xFF;
        int finalGreen = (color >>> 8) & 0xFF;
        int finalBlue = color & 0xFF;

        finalRed -= 128;
        finalGreen -= 128;
        finalBlue -= 128;

        finalRed = (int)(finalRed * amount);
        finalGreen = (int)(finalGreen * amount);
        finalBlue = (int)(finalBlue * amount);

        finalRed += 128;
        finalGreen += 128;
        finalBlue += 128;

        return (finalRed << 16) + (finalGreen << 8) + finalBlue;
    }
}
