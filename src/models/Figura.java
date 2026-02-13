package models;

import processing.core.PApplet;

public abstract class Figura {
    protected Posicion posicion;
    protected Borde borde;
    protected int color;
    
    // Constructor
    public Figura(Posicion posicion, Borde borde, int color) {
        this.posicion = posicion;
        this.borde = borde;
        this.color = color;
    }
    
    // Método abstracto
    public abstract void dibujar(PApplet p);
    
    //  NUEVO MÉTODO PARA MOVER HORIZONTALMENTE
    public void moverHorizontal() {
        float xOriginal = this.posicion.getX();
        this.posicion.setX(xOriginal + 1);
    }
    
    // Método para mover con cantidad personalizada
    public void moverHorizontal(float cantidad) {
        float xOriginal = this.posicion.getX();
        this.posicion.setX(xOriginal + cantidad);
    }
    
    // Método para mover verticalmente (opcional pero útil)
    public void moverVertical() {
        float yOriginal = this.posicion.getY();
        this.posicion.setY(yOriginal + 1);
    }
    
    // Getters
    public Posicion getPosicion() { return posicion; }
    public Borde getBorde() { return borde; }
    public int getColor() { return color; }
    
    // Setters
    public void setPosicion(Posicion posicion) { this.posicion = posicion; }
    public void setBorde(Borde borde) { this.borde = borde; }
    public void setColor(int color) { this.color = color; }
}