/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author CIMAD2
 */
public class RectanguloMovible extends Rectangulo {
    private int velocidad;

    public RectanguloMovible(int velocidad, double x1, double y1, double x2, double y2) {
        super(x1, y1, x2, y2);
        this.velocidad = velocidad;
    }
@Override
public void moverHorizontal(double unidades) {
    x1 = x1 + (unidades * velocidad);
    x2 = x2 + (unidades * velocidad);
}

// Sobrecarga: moverHorizontal con numero de veces
public void moverHorizontal(double unidades, int veces) {
    for (int i = 0; i < veces; i++) {
        x1 = x1 + (unidades * velocidad);
        x2 = x2 + (unidades * velocidad);
    }
}

@Override
public String toString() {
    return super.toString() + "\nVelocidad: " + velocidad;
}
    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
    
}