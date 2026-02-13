package models;

import processing.core.PApplet;

public class Robot extends Figura {

    // COMPOSICIÓN: el robot está formado por objetos
    private Caja cuerpo;
    private Caja piernaIzq;
    private Caja piernaDer;
    private Circulo cabeza;
    private Circulo ojoIzq;
    private Circulo ojoDer;

    private float velocidadX;

    // CONSTRUCTOR con todos los atributos
    public Robot(Posicion posicion, Borde borde, int color, float velocidadX) {
        super(posicion, borde, color);
        this.velocidadX = velocidadX;

        cuerpo = new Caja(
                new Posicion(posicion.getX(), posicion.getY()),
                new Dimension(80, 100),
                borde,
                color
        );

        piernaIzq = new Caja(
                new Posicion(posicion.getX() - 20, posicion.getY() + 80),
                new Dimension(20, 60),
                borde,
                color
        );

        piernaDer = new Caja(
                new Posicion(posicion.getX() + 20, posicion.getY() + 80),
                new Dimension(20, 60),
                borde,
                color
        );

        cabeza = new Circulo(
                new Posicion(posicion.getX(), posicion.getY() - 80),
                40,
                borde,
                color
        );

        ojoIzq = new Circulo(
                new Posicion(posicion.getX() - 15, posicion.getY() - 80),
                8,
                new Borde(0, 0),
                0
        );

        ojoDer = new Circulo(
                new Posicion(posicion.getX() + 15, posicion.getY() - 80),
                8,
                new Borde(0, 0),
                0
        );
    }

    // Método obligatorio
    @Override
    public void dibujar(PApplet p) {
        cabeza.dibujar(p);
        cuerpo.dibujar(p);
        piernaIzq.dibujar(p);
        piernaDer.dibujar(p);
        ojoIzq.dibujar(p);
        ojoDer.dibujar(p);
    }

    // Movimiento con rebote
    public void mover(PApplet p) {

        posicion.setX(posicion.getX() + velocidadX);

        if (posicion.getX() > p.width - 60 || posicion.getX() < 60) {
            velocidadX *= -1;
        }

        // Actualizar todas las partes
        cuerpo.getPosicion().setX(posicion.getX());
        piernaIzq.getPosicion().setX(posicion.getX() - 20);
        piernaDer.getPosicion().setX(posicion.getX() + 20);
        cabeza.getPosicion().setX(posicion.getX());
        ojoIzq.getPosicion().setX(posicion.getX() - 15);
        ojoDer.getPosicion().setX(posicion.getX() + 15);
    }

    // Permitir cambiar color desde draw()
    @Override
    public void setColor(int nuevoColor) {
        this.color = nuevoColor;
        cuerpo.setColor(nuevoColor);
        piernaIzq.setColor(nuevoColor);
        piernaDer.setColor(nuevoColor);
        cabeza.setColor(nuevoColor);
    }
}
