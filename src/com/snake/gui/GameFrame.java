package com.snake.gui;

import com.snake.game.Game;

import javax.swing.*;

public class GameFrame extends JFrame {

    // Constructor
    public GameFrame(){
        this.setTitle("Snake Game - 1er Proyecto");

        Game game  = new Game(); //Instancia el juego completo
        this.add(new GamePanel(game));// Se lo pasa al panel visual

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //hace que se cierre(metodo para matar proceso)
        this.setResizable(false);//hace que el usuario no pueda modificar la ventana(tamaño)
        this.pack();//para temas de redimensionamiento
        this.setVisible(true);//hace que la ventana sea visible
        this.setLocationRelativeTo(null);//hace que la ventana se encuentre centrada

    }
}
