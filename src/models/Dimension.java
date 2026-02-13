package models;

public class Dimension {
    private int ancho;
    private int alto;
    
    public Dimension(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    
    // ✅ MÉTODOS CORRECTOS
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    
    // ❌ NO TIENE getHorizontal() ni getVertical()
    // Si los quieres, añádelos:
    /*
    public int getHorizontal() { return ancho; }
    public int getVertical() { return alto; }
    */
    
    // Setters
    public void setAncho(int ancho) { this.ancho = ancho; }
    public void setAlto(int alto) { this.alto = alto; }
}