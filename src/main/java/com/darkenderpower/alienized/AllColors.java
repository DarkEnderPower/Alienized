package com.darkenderpower.alienized;

import java.awt.*;
import java.util.Random;

public class AllColors {

    //Vanilla Colors

    //Mod Colors
    public static final Color TINT = new Color(0, 0, 0, 80);
    //TODO MOVE SOMEHOW TO CONFIG
    public static final Color TEXT_COLOR = new Color(100, 100, 100);
    //TODO MOVE SOMEHOW TO CONFIG
    public static final Color MOD_COLOR = new Color(90, 200, 90);


    public static Color getRandomColor() {
        Random random = new Random(255);

        return new Color(random.nextInt(), random.nextInt(), random.nextInt());
    }

}
