package com.snake.gui;

import com.snake.config.GameConfig;
import com.snake.game.Game;
import com.snake.input.KeyboardHandler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel implements ActionListener {

    private final Game game;
    private final Timer timer;

    //CONSTRUCTOR
    public GamePanel(Game game) {
        this.game = game;
        this.setPreferredSize(new Dimension(GameConfig.SCREEN_SIZE, GameConfig.SCREEN_SIZE));
        this.setBackground(Color.black);
        this.setFocusable(true);

        //Con esto le pasamos la Snake al manejador del teclado
        this.addKeyListener(new KeyboardHandler(game.getSnake())); //Para mover la Snake

        this.timer = new Timer(GameConfig.DELAY, this);
        this.timer.start(); // para que se redibuje nuestra ventana, para saber qué hace en tiempo real
    }

    @Override
    public void actionPerformed(ActionEvent e) { //darle vida al juego
        game.update();
        if (!game.isRunning()){
            timer.stop();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) { //dejar por std, en caso de actualizaciones
        super.paintComponent(g);

        //Dibujar la Comida
        Point foodPos = game.getFood().getPosition();
        g.setColor(Color.RED);
        g.fillOval(foodPos.x * GameConfig.TILE_SIZE, foodPos.y * GameConfig.TILE_SIZE, GameConfig.TILE_SIZE, GameConfig.TILE_SIZE);


        //Dibujar la Snake
        java.util.List<Point> body = game.getSnake().getBODY_SNAKE();
        for (int i = 0; i < body.size(); i++) {
            Point p = body.get(i);
            g.setColor(i == 0 ? Color.green : new Color(40,100,40));//Distingue la cabeza del cuerpo
            g.fillRect(p.x * GameConfig.TILE_SIZE, p.y * GameConfig.TILE_SIZE, GameConfig.TILE_SIZE, GameConfig.TILE_SIZE);
        }

        //Cuadro Game Over
        if (!game.isRunning()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            String msg = "Game Over";
            FontMetrics fm = g.getFontMetrics();
            g.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
        }
    }
}
