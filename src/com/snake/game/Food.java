package com.snake.game;

import com.snake.config.GameConfig;

import java.awt.*;
import java.util.Random;

public class Food {
    private Point position;
    private final Random random;

    //Constructor
    public Food() {
        this.random = new Random();
        this.position = new Point();
        generateNewPoint();
    }

    //Métodos
    public Point getPosition() {
        return position;
    }

    public void generateNewPoint(){
        int x = random.nextInt(GameConfig.GRID_SIZE);
        int y = random.nextInt(GameConfig.GRID_SIZE);
        position.setLocation(x,y);
    }
}
