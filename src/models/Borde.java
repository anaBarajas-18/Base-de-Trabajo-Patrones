package models;

public class Borde {
    private int ancho;
    private int color;
    
    public Borde(int ancho, int color) {
        this.ancho = ancho;
        this.color = color;
    }
    
    public Borde() {
        this(0, 0);
    }
    
    public int getAncho() { return ancho; }
    public int getColor() { return color; }
    
    public void setAncho(int ancho) { 
        if (ancho >= 0) this.ancho = ancho; 
    }
    
    public void setColor(int color) { this.color = color; }
}