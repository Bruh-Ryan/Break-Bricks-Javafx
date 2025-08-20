package com.ryanmadeit;

import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class BricksAndBoom extends GridPane {
    private Rectangle[][] brickArray;

    public BricksAndBoom(int mapNumber) {
        int[][] matrix = {
            {0, 1, 1, 0},
            {1, 1, 1, 1},
            {1, 1, 1, 1},
            {0, 1, 1, 0}
        };
        brickArray = new Rectangle[matrix.length][matrix[0].length];
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 1) {
                    Rectangle brickwalls = new Rectangle(40, 20);
                    brickwalls.setFill(Color.YELLOW);
                    brickwalls.setStroke(Color.BLACK);
                    brickwalls.setStrokeWidth(1);
                    this.add(brickwalls, col, row);
                    brickArray[row][col] = brickwalls;
                }
            }
        }
    }

    public Rectangle getBrickAt(int row, int col) {
        if (row >= 0 && row < brickArray.length && col >= 0 && col < brickArray[0].length) {
            return brickArray[row][col];
        }
        return null;
    }

    public void removeBrick(Rectangle brick) {
        for (int row = 0; row < brickArray.length; row++) {
            for (int col = 0; col < brickArray[0].length; col++) {
                if (brickArray[row][col] == brick) {
                    brickArray[row][col] = null;
                    break;
                }
            }
        }
        getChildren().remove(brick);
    }

    public boolean hasBricks() {
        for (Rectangle[] row : brickArray) {
            for (Rectangle brick : row) {
                if (brick != null) {
                    return true;
                }
            }
        }
        return false;
    }
}