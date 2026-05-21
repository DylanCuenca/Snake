package com.snake.game;

public class Game {
    private final Snake snake;
    private final Food food;
    private boolean running;

    //Constructor
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.running = true;
    }

    //Getters
    public Snake getSnake() {
        return snake;
    }

    public Food getFood() {
        return food;
    }

    public boolean isRunning() {
        return running;
    }

    //Métodos
    public void update(){
        if (!running){
            return;
        }
        snake.move();

        //revisa si la snake comió
        if (snake.getHead().equals(food.getPosition())){
            snake.grow();
            food.generateNewPoint();
        }

        // revisa si la snake chocó
        if (snake.checkSelfCollision() || snake.checkWallColission()){
            running = false;
        }


    }
}
