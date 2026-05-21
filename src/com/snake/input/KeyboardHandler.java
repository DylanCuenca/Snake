package com.snake.input;

import com.snake.game.Direction;
import com.snake.game.Snake;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyboardHandler extends KeyAdapter {
    private final Snake snake;

    //Constructor
    public KeyboardHandler(Snake snake) {
        this.snake = snake;
    }

    //Métodos
    @Override
    public void keyPressed(KeyEvent e) { //Controles para el juego
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP -> snake.setDirection(Direction.UP);
            case KeyEvent.VK_S, KeyEvent.VK_DOWN  -> snake.setDirection(Direction.DOWN);
            case KeyEvent.VK_A, KeyEvent.VK_LEFT  -> snake.setDirection(Direction.LEFT);
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> snake.setDirection(Direction.RIGHT);
        }
    }
}
