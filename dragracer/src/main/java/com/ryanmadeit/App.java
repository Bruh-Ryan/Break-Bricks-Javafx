package com.ryanmadeit;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.robot.Robot;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {
    private double  Width = 800;
    private double  Height = 800;
    private double  rectH=10;
    private double  rectW = 800;
    private double  cubeH=20;
    private double  cubeW=80;
    private Scene scene ;

    private double speed = 4; // pixels per frame
    private int dirX = 1; // 1 = right, -1 = left
    private int dirY = 1; // 1 = down, -1 = up
    private double posXofBall;
    private double posYofBall;
    private int hitsides=0;
    private int score=0;
    private Label scores; 
    private boolean visible=false;
   

    private double  rectPosX= Height-rectW ;
    private double  rectPosY= Width-rectH;
    private double  cubePosX=Width/2;
    private double  cubePosY=Height-rectH-cubeH;

    private Circle enemyCircle;
    private  Rectangle rectangle ;
    private  Rectangle enemyRect2;
    private Rectangle cube;
    private  enemyPalace rect ;
    Pane root ;

    @Override
    public void start(Stage primaryStage) { 
        root = new Pane();
        
        root.setBackground(new Background(
        new BackgroundFill(Color.HOTPINK, CornerRadii.EMPTY, Insets.EMPTY)));

        rectangle = new Rectangle(rectW,rectH,Color.AQUA);
        rectangle.setLayoutX(rectPosX);
        rectangle.setLayoutY(rectPosY);

        cube = new Rectangle(cubeW, cubeH, Color.BEIGE);
        cube.setX(Width / 2 - cubeW / 2);
        cube.setY(Height - rectH - cubeH - 5);

      // Create enemy circle using the enemyCircles class
        enemyCircles ec = new enemyCircles();
        enemyCircle = ec.enemyCircle(); 
        enemyCircle.setLayoutX(Width / 2);
        enemyCircle.setLayoutY(0);

     // score board:
        HBox scoreBox = new HBox(10);
        scores = new Label("["+score+"]");
        scoreBox.getChildren().add(scores);
        scoreBox.setAlignment(Pos.TOP_RIGHT);

    //  enemy palace rect:
        rect = new enemyPalace();
        enemyRect2 = rect.enemyPlace();

        // Add all to root
        root.getChildren().addAll(rectangle, cube, enemyCircle,scoreBox);

        scene = new Scene(root, Width, Height);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Touch Death");
        primaryStage.setResizable(false);
        primaryStage.show();
      
       
        getpos(); 
        //mouse event:
        scene.setOnMouseMoved(eh->{
            double mouseX = eh.getSceneX(); // X position of mouse in scene
            cube.setX(mouseX - cubeW / 2); 
        });
        scene.setOnMouseEntered(e -> {
            Robot robot = new Robot();
            double centerX = primaryStage.getX() + scene.getWidth() / 2;
            double centerY = primaryStage.getY() + scene.getHeight() / 2;
            robot.mouseMove(centerX, centerY);
        });

       new AnimationTimer() {
            @Override
            public void handle(long now) {
                    
                    update();
                    
            }
        }.start();

    } 

    private int hitEnemy=0;
public void update() {
    if(hitsides/10==1 && hitsides%10==0){
            speed+=1;
            score+=hitsides;
            hitsides=0;
            if (score >= 20 && !visible) {
                root.getChildren().add(enemyRect2);
                visible = true; // mark it as added
                //enemy palace code
                if(enemyRect2.getBoundsInParent().intersects(enemyCircle.getBoundsInParent())){
                        hitEnemy++;
                        if(hitEnemy>5){
                            root.getChildren().remove(enemyRect2);
                        }
                }
                
        }
            
    }
        // Move circle
        enemyCircle.setTranslateX(enemyCircle.getTranslateX() + dirX * speed);
        enemyCircle.setTranslateY(enemyCircle.getTranslateY() + dirY * speed);

        // Right and left bounds
        if (enemyCircle.getTranslateX() >= 400 || enemyCircle.getTranslateX() <= -400) {
            dirX = -dirX;
            hitsides++;
            score++;
            scores.setText("[" + score + "]");
        }

        // Top and bottom bounds
        if (enemyCircle.getTranslateY() >= 900 || enemyCircle.getTranslateY() <= 0) {
            dirY = -dirY;
            hitsides++;
            score++;
            scores.setText("[" + score + "]");
        }

        // Collision with cube
        if (enemyCircle.getBoundsInParent().intersects(cube.getBoundsInParent())) {
            
            dirY = -dirY;
            hitsides++;
            score++;
            scores.setText("[" + score + "]");
        }
        if(enemyCircle.getBoundsInParent().intersects(rectangle.getBoundsInParent())){
            hitsides=0;
            score=0;
            speed=3;
            scores.setText("[" + score + "]");
            resetEnemy();
            } 
        
}
    
    private void resetEnemy(){
        enemyCircle.setTranslateX(posXofBall);
        enemyCircle.setTranslateY(posYofBall);
        root.getChildren().remove(enemyRect2);
        
    }
    private void getpos(){
        posXofBall=enemyCircle.getTranslateX();
        posYofBall=enemyCircle.getTranslateY(); 
    }

    
    

    public static void main(String[] args) {
        launch(args);
    }
}
