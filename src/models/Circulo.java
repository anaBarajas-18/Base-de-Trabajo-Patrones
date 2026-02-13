package models;

import processing.core.PApplet;

public class Circulo extends Figura {
    private float radio;
    
    public Circulo(Posicion posicion, float radio, Borde borde, int color) {
        super(posicion, borde, color);
        this.radio = radio;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.stroke(borde.getColor());
        p.strokeWeight(borde.getAncho());
        p.fill(color);
        p.circle(posicion.getX(), posicion.getY(), radio * 2);
    }
    
    public float getRadio() { return radio; }
    public void setRadio(float radio) { 
        if (radio > 0) this.radio = radio; 
    }
}