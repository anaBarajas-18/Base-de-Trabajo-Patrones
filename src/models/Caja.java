package models;

import processing.core.PApplet;

public class Caja extends Figura {
    private Dimension dimension;
    
    public Caja(Posicion posicion, Dimension dimension, Borde borde, int color) {
        super(posicion, borde, color);
        this.dimension = dimension;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.stroke(borde.getColor());
        p.strokeWeight(borde.getAncho());
        p.fill(color);
        int ancho = this.dimension.getAncho();
        int alto = this.dimension.getAlto();
        p.rect(posicion.getX(), posicion.getY(), ancho, alto);
    }
    
    public Dimension getDimension() { return dimension; }
    public void setDimension(Dimension dimension) { this.dimension = dimension; }
}