/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author CIMAD2
 */
public class RectanguloColoreado extends Rectangulo {
    private String color;

    public RectanguloColoreado(String color, double x1, double y1, double x2, double y2) {
        super(x1, y1, x2, y2);
        this.color = color;
    }
@Override
public double calcularArea() {
    double ancho = x2 - x1;
    double alto = y2 - y1;
    return ancho * alto;
}

// Sobrecarga: calcularArea con escala
public double calcularArea(double escala) {
    double ancho = (x2 - x1) * escala;
    double alto = (y2 - y1) * escala;
    return ancho * alto;
}

@Override
public String toString() {
    return super.toString() + "\nColor: " + color;
}
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
}
