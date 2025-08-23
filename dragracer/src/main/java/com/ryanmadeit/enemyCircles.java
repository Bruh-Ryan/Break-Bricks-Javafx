package com.ryanmadeit;
import java.util.Random;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class enemyCircles{

    private Random random = new Random();

    public Color getColor(){
        int origin=0;
        int bound=100;
        int red = random.nextInt(origin, bound);
        int green= random.nextInt(origin, bound);
        int blue = random.nextInt(origin, bound);

        return Color.rgb(red, green, blue);
    }
    public Circle enemyCircle (){
        Circle enemyCircles = new Circle(10);
        enemyCircles.setFill(getColor());
        return enemyCircles;

    }
}
