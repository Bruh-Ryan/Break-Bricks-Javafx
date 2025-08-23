package com.ryanmadeit;

import java.util.Random;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class enemyPalace{

    private Random random = new Random();
    private  Rectangle palace;

    public Color getColor(){
        int origin=0;
        int bound=100;
        int red = random.nextInt(origin, bound);
        int green= random.nextInt(origin, bound);
        int blue = random.nextInt(origin, bound);

        return Color.rgb(red, green, blue);
    }
    public Rectangle enemyPlace(){
        double origin=100;
        double bound=600;
        double posX=random.nextDouble(origin,bound);
        double posY=random.nextDouble(origin,bound);
        palace = new Rectangle(50,10,getColor());
        palace.setLayoutX(posX);
        palace.setLayoutY(posY);

        return palace;
    }

    public Pane removeEnemy(Pane gameroot){

        gameroot.getChildren().remove(palace);

        return gameroot;

    }
}
