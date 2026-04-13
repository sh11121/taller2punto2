package modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CIMAD2
 */
public class Rectangulo {
 protected double x1;
protected double y1;
protected double x2;
protected double y2;

    public Rectangulo(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }
public double calcularArea() {
    double ancho = x2 - x1;
    double alto = y2 - y1;
    return ancho * alto;
}

public void cambiarEscala(double escala) {
    x2 = x1 + (x2 - x1) * escala;
    y2 = y1 + (y2 - y1) * escala;
}

public boolean contienePunto(double x, double y) {
    return (x >= x1 && x <= x2 && y >= y1 && y <= y2);
}

public void moverHorizontal(double unidades) {
    x1 = x1 + unidades;
    x2 = x2 + unidades;
}

public void moverVertical(double unidades) {
    y1 = y1 + unidades;
    y2 = y2 + unidades;
}

@Override
public String toString() {
    return "Rectangulo: (" + x1 + ", " + y1 + ") - (" + x2 + ", " + y2 + ")";
}
    public double getX1() {
        return x1;
    }

    public void setX1(double x1) {
        this.x1 = x1;
    }

    public double getY1() {
        return y1;
    }

    public void setY1(double y1) {
        this.y1 = y1;
    }

    public double getX2() {
        return x2;
    }

    public void setX2(double x2) {
        this.x2 = x2;
    }

    public double getY2() {
        return y2;
    }

    public void setY2(double y2) {
        this.y2 = y2;
    }

}
