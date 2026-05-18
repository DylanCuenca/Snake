package com.snake.gui;

import com.snake.logic.Controles;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {

    //Ajustes del mundo
    static final int PANTALLA = 600;//ancho de pantalla
    static final int TAMANIO_CUADRITO = 25;
    static final int CUADRITOS_EN_PARALELO = (int) PANTALLA/TAMANIO_CUADRITO;

    //Viborita
    static final int TAMANIO_TOTAL_SNAKE = (PANTALLA * PANTALLA)/TAMANIO_CUADRITO;//determina el tamaño de la vibora
    int[] snakeX = new int[TAMANIO_TOTAL_SNAKE]; //posición en eje x
    int[] snakeY = new int[TAMANIO_TOTAL_SNAKE]; //posición en eje y
    int cuerpoSnake = 3; //tamaño de cuerpo inicial
    char direccion = 'd'; // controles(aswd)

    //Comida
    int comidaX;
    int comidaY;

    //Timer
    boolean running = true;
    static final int DELAY = 100; //velocidad de movimiento
    Timer timer;

    //Otros
    Random random = new Random();

    //CONSTRUCTOR
    public GamePanel() {
        this.setPreferredSize(new Dimension(PANTALLA, PANTALLA));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(new Controles()); //Para mover la viborita
        iniciarJuego();
    }

    public void iniciarJuego(){
        agregarComida();
        timer = new Timer(DELAY, this);
        timer.start(); // para que se redibuje nuestra ventana, para saber que hace en tiempo real

    }
    public void agregarComida(){
        comidaX = random.nextInt(CUADRITOS_EN_PARALELO) * TAMANIO_CUADRITO;
        comidaY = random.nextInt(CUADRITOS_EN_PARALELO) * TAMANIO_CUADRITO;
    }
    public void moverSerpiente(){
        for (int i = cuerpoSnake; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }
        switch (direccion) {
            case 'w' -> snakeY[0] = snakeY[0] - TAMANIO_CUADRITO;
            case 's' -> snakeY[0] = snakeY[0] + TAMANIO_CUADRITO;
            case 'd' -> snakeX[0] = snakeX[0] + TAMANIO_CUADRITO;
            case 'a' -> snakeX[0] = snakeX[0] - TAMANIO_CUADRITO;
        }
    }
    public void checkComida(){
        if (snakeX[0] == comidaX && snakeY[0] == comidaY){
            cuerpoSnake++;
            agregarComida();
        }

    }
    public void checkColisiones(){
        if (snakeX[0] < 0) {
            running = false;
        }
        if (snakeY[0] < 0){
            running = false;
        }
        if (snakeX[0] > PANTALLA - TAMANIO_CUADRITO){
            running = false;
        }
        if (snakeY[0] > PANTALLA - TAMANIO_CUADRITO){
            running = false;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) { //darle vida al juego
        if (running){
            moverSerpiente();
            checkComida();
            checkColisiones();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) { //dejar por std, en caso de actualizaciones
        super.paintComponent(g);
        for (int i = 0; i < CUADRITOS_EN_PARALELO ; i++) { //Genera la cuadrícula
            g.drawLine(0, TAMANIO_CUADRITO * i, PANTALLA, TAMANIO_CUADRITO * i);
            g.drawLine(TAMANIO_CUADRITO * i, 0, TAMANIO_CUADRITO * i, PANTALLA);
        }

        g.setColor(Color.red); //color de la comida
        g.fillOval(comidaX,comidaY,TAMANIO_CUADRITO, TAMANIO_CUADRITO); //forma de comida(ovalo)

        g.setColor(Color.green);
        for (int i = 0; i < cuerpoSnake; i++) {
            g.fillRect(snakeX[i], snakeY[i], TAMANIO_CUADRITO, TAMANIO_CUADRITO);
        }
    }

    public class Controles  extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyChar()){
                case 'w' -> direccion = 'w';
                case 's' -> direccion = 's';
                case 'd' -> direccion = 'd';
                case 'a' -> direccion = 'a';
            }
        }
    }
}
