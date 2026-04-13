package controlador;

import modelo.Rectangulo;
import modelo.RectanguloColoreado;
import modelo.RectanguloMovible;
import vista.VistaRectangulo;

public class ControladorRectangulo {

    private Rectangulo rectangulo;
    private VistaRectangulo vista;

    public ControladorRectangulo(Rectangulo rectangulo, VistaRectangulo vista) {
        this.rectangulo = rectangulo;
        this.vista = vista;
    }

    public VistaRectangulo getVista() {
        return vista;
    }

    public void setVista(VistaRectangulo vista) {
        this.vista = vista;
    }
    

    public ControladorRectangulo(VistaRectangulo vista) {
        this.vista = vista;
    }

    public void crearRectangulo(double x1, double y1, double x2, double y2) {
        rectangulo = new Rectangulo(x1, y1, x2, y2);
        vista.mostrarResultado("Rectangulo creado: " + rectangulo.toString());
    }

    public void crearRectanguloColoreado(double x1, double y1, double x2, double y2, String color) {
        rectangulo = new RectanguloColoreado(color,x1, y1, x2, y2);
        vista.mostrarResultado("Rectangulo coloreado creado: " + rectangulo.toString());
    }

    public void crearRectanguloMovible(double x1, double y1, double x2, double y2, int velocidad) {
        rectangulo = new RectanguloMovible(velocidad,x1, y1, x2, y2);
        vista.mostrarResultado("Rectangulo movible creado: " + rectangulo.toString());
    }

    public void calcularArea() {
        if (rectangulo == null) {
            vista.mostrarError("Primero debe crear un rectangulo");
            return;
        }
        double area = rectangulo.calcularArea();
        vista.mostrarResultado("Area: " + area);
    }

    public void escalar(double escala) {
        if (rectangulo == null) {
            vista.mostrarError("Primero debe crear un rectangulo");
            return;
        }
        rectangulo.cambiarEscala(escala);
        vista.mostrarResultado("Rectangulo escalado: " + rectangulo.toString());
    }

    public void mover(String direccion, double unidades) {
        if (rectangulo == null) {
            vista.mostrarError("Primero debe crear un rectangulo");
            return;
        }
        if (direccion.equals("horizontal")) {
            rectangulo.moverHorizontal(unidades);
        } else {
            rectangulo.moverVertical(unidades);
        }
        vista.mostrarResultado("Rectangulo movido: " + rectangulo.toString());
    }

    public void verificarPunto(double x, double y) {
        if (rectangulo == null) {
            vista.mostrarError("Primero debe crear un rectangulo");
            return;
        }
        boolean contiene = rectangulo.contienePunto(x, y);
        if (contiene) {
            vista.mostrarResultado("El punto (" + x + ", " + y + ") SI esta dentro del rectangulo");
        } else {
            vista.mostrarResultado("El punto (" + x + ", " + y + ") NO esta dentro del rectangulo");
        }
    }

    public Rectangulo getRectangulo() {
        return rectangulo;
    }
}