package repaso;

import processing.core.PApplet;
import models.*;

public class Repaso extends PApplet {

    private Robot miRobot;

    public static void main(String[] args) {
        PApplet.main("repaso.Repaso");
    }

    @Override
    public void settings() {
        size(600, 600);
    }

    @Override
    public void setup() {

        rectMode(CENTER);
        ellipseMode(CENTER);

        // Instanciar el objeto Robot
        miRobot = new Robot(
                new Posicion(300, 300),   // posición inicial
                new Borde(2, color(0)),   // borde
                color(100, 150, 255),     // color inicial
                3                         // velocidad
        );
    }

    @Override
    public void draw() {

        background(220);

        // Movimiento
        miRobot.mover(this);

        // Modificación de atributos desde draw()
        miRobot.setColor(color(
                (int) random(255),
                (int) random(255),
                (int) random(255)
        ));

        // Dibujar objeto
        miRobot.dibujar(this);
    }
}
