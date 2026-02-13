package models;

import processing.core.PApplet;

public class Elipse extends Figura {
    private float ancho;
    private float alto;
    
    public Elipse(Posicion posicion, float ancho, float alto, Borde borde, int color) {
        super(posicion, borde, color);
        this.ancho = ancho;
        this.alto = alto;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.stroke(borde.getColor());
        p.strokeWeight(borde.getAncho());
        p.fill(color);
        p.ellipse(posicion.getX(), posicion.getY(), ancho, alto);
    }
    
    public float getAncho() { return ancho; }
    public float getAlto() { return alto; }
    public void setAncho(float ancho) { this.ancho = ancho; }
    public void setAlto(float alto) { this.alto = alto; }
}