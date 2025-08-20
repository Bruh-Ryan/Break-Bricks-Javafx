package com.ryanmadeit;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {
    //game constants
    private static final double Width = 600;
    private static final double Height = 600;
    private static final double BALL_RADIUS = 10;
    private static final double BALL_SPEED = 5.0;

    //game variables
    private double ballX = Width / 2;
    private double ballY = Height - 25 - BALL_RADIUS;
    private double ballDX = BALL_SPEED;
    private double ballDY = -BALL_SPEED;
    private boolean hit = false;
    private boolean gameStarted = false;
    private Rectangle rect;
    private Circle ball;
    private BricksAndBoom bricks;

    @Override
    public void start(Stage primaryStage) {
        // Root that stacks layers (keeps children centered by default)
        StackPane root = new StackPane();

        // The square "game area"
        Pane gameRoot = new Pane();
        gameRoot.setPrefSize(Width, Width);
        gameRoot.setMinSize(Width, Width);
        gameRoot.setMaxSize(Width, Width);

        //rectangle 
        rect = new Rectangle(50, 25);
        rect.setFill(Color.BLUE);
        //ball
        ball = new Circle(BALL_RADIUS);
        ball.setFill(Color.AQUA);
        rect.setLayoutX(gameRoot.getMaxWidth() / 2 - rect.getWidth() / 2);
        rect.setLayoutY(Height - 25);
        ball.setLayoutX(ballX);
        ball.setLayoutY(ballY);

        System.out.println(rect.getLayoutBounds());
        gameRoot.getChildren().addAll(rect, ball);

        // Backgrounds
        gameRoot.setBackground(new Background(
            new BackgroundFill(Color.YELLOWGREEN, CornerRadii.EMPTY, Insets.EMPTY)));
        root.setBackground(new Background(
            new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)));

        // HBox with buttons
        HBox horizontal = new HBox(20); 
        Button startButton = new Button("Start");
        Button optionsButton = new Button("Options");
        horizontal.getChildren().addAll(startButton, optionsButton);
        horizontal.setAlignment(Pos.BOTTOM_CENTER);
        StackPane.setMargin(horizontal, new Insets(0, 0, 80, 0));

        // Add nodes in order: game area, then buttons
        root.getChildren().addAll(gameRoot, horizontal);

        // Align gameRoot at top center
        StackPane.setAlignment(gameRoot, Pos.TOP_CENTER);

        // Scene taller than square (600x800)
        Scene scene = new Scene(root, 600, 800);

        //bricks
        bricks = new BricksAndBoom(1);
        bricks.setLayoutX(Width / 2 - 160 / 2); // Center grid (4 columns * 40px = 160px wide)
        bricks.setLayoutY(50);
        gameRoot.getChildren().add(bricks);

        // Mouse control for paddle
        scene.setOnMouseMoved(e -> {
            double mouseX = e.getX();
            double clampedX = Math.max(0, Math.min(mouseX, gameRoot.getWidth() - rect.getWidth()));
            rect.setLayoutX(clampedX);
        });

        // Start game
        startButton.setOnAction(eh -> {
            gameStarted = true;
            scene.setCursor(Cursor.NONE);
        });

        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Hit Bricks");
        primaryStage.show();

        // Game loop
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (gameStarted) {
                    update();
                }
            }
        }.start();
    }
    
    public void update() {
        // Move ball
        ballX += ballDX;
        ballY += ballDY;

        // Update ball position
        ball.setLayoutX(ballX);
        ball.setLayoutY(ballY);

        // Wall collisions
        if (ballX - BALL_RADIUS < 0 || ballX + BALL_RADIUS > Width) {
            ballDX = -ballDX; // Reverse horizontal direction
        }
        if (ballY - BALL_RADIUS < 0) {
            ballDY = -ballDY; // Reverse vertical direction (top wall)
        }
        if (ballY + BALL_RADIUS > Height) {
            // Ball missed paddle, reset
            resetBall();
        }

        // Paddle collision
        Bounds ballBounds = ball.getBoundsInParent();
        Bounds paddleBounds = rect.getBoundsInParent();
        if (ballBounds.intersects(paddleBounds)) {
            ballDY = -Math.abs(ballDY); // Bounce upward
            hit = true;
        } else {
            hit = false;
        }

        // Brick collisions
        if (bricks != null) {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    Rectangle brick = bricks.getBrickAt(row, col);
                    if (brick != null && ballBounds.intersects(brick.getBoundsInParent())) {
                        bricks.removeBrick(brick); // Remove from GridPane and array
                        ballDY = -ballDY; // Reverse vertical direction
                        hit = true;
                    }
                }
            }
            // Check if all bricks are gone
            if (!bricks.hasBricks()) {
                bricks = null; // No more bricks
                gameStarted = false; // Pause game for win condition
            }
        }
    }

    public void resetBall() {
        ballX = Width / 2;
        ballY = Height - 25 - BALL_RADIUS;
        ballDX = BALL_SPEED;
        ballDY = -BALL_SPEED;
        ball.setLayoutX(ballX);
        ball.setLayoutY(ballY);
        gameStarted = false; // Pause until Start is clicked
    }

    public static void main(String[] args) {
        launch(args);
    }
}