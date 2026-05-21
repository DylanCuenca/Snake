package com.snake.game;

import com.snake.config.GameConfig;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Snake {
    private final List<Point> BODY_SNAKE;
    private Direction direction;

    //Constructor
    public Snake(){
        BODY_SNAKE = new ArrayList<>();
        int center = GameConfig.GRID_SIZE/2;
        BODY_SNAKE.add(new Point(center, center));//Posición de la cabeza(center)
        BODY_SNAKE.add(new Point(center -1, center));//Posición del medio
        BODY_SNAKE.add(new Point(center -2, center));//Posición de cola
        direction = Direction.RIGHT;
    }
    //Getters & Setters
    public Direction getDirection() {
        return direction;
    }

    public List<Point> getBODY_SNAKE() {
        return BODY_SNAKE;
    }

    public Point getHead(){ //posicion de la cabeza
        return BODY_SNAKE.get(0);
    }

    public void setDirection(Direction newDir) {
        //Esto es para que no se suicide dandese la vuelta de golpe
        if (newDir == Direction.UP && this.direction != Direction.DOWN){
            this.direction = newDir;
        }
        if (newDir == Direction.DOWN && this.direction != Direction.UP) {
            this.direction = newDir;
        }
        if (newDir == Direction.LEFT && this.direction != Direction.RIGHT) {
            this.direction = newDir;
        }
        if (newDir == Direction.RIGHT && this.direction != Direction.LEFT) {
            this.direction = newDir;
        }
    }

    //Métodos de Snake
    public void move() {
        for (int i = BODY_SNAKE.size() - 1; i > 0; i--) {// Mover el cuerpo (el de atrás sigue al de adelante)
            BODY_SNAKE.get(i).setLocation(BODY_SNAKE.get(i - 1));
        }
        // Mover la cabeza
        Point head = BODY_SNAKE.get(0);
        switch (direction) {
            case UP -> head.y--;
            case DOWN -> head.y++;
            case LEFT -> head.x--;
            case RIGHT -> head.x++;
        }
    }
    public  void grow(){//Hace crecer la Snake
        BODY_SNAKE.add(new Point(BODY_SNAKE.get(BODY_SNAKE.size()-1)));
    }

    public boolean checkSelfCollision(){//Controla que la Snake no choque consigo misma
        Point head = BODY_SNAKE.get(0);
        for (int i = 1; i < BODY_SNAKE.size() ; i++) {
            if (head.equals(BODY_SNAKE.get(i))){
                return true;
            }
        }
        return false;
    }

    public boolean checkWallColission(){//Revisa si la Snake salió de los bordes
        Point head = BODY_SNAKE.get(0);
        return  head.x < 0 || head.x >= GameConfig.GRID_SIZE ||
                head.y < 0 || head.y >= GameConfig.GRID_SIZE;
    }

}
