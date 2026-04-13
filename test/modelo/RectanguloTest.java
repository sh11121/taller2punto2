package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class RectanguloTest {

    private Rectangulo rectangulo;

    @Before
    public void setUp() {
        rectangulo = new Rectangulo(10, 10, 110, 60);
    }

    @Test
    public void testCalcularArea() {
        assertEquals(5000.0, rectangulo.calcularArea(), 0.01);
    }

    @Test
    public void testCambiarEscala() {
        rectangulo.cambiarEscala(2);
        assertEquals(210.0, rectangulo.getX2(), 0.01);
        assertEquals(110.0, rectangulo.getY2(), 0.01);
    }

    @Test
    public void testContienePuntoAdentro() {
        assertTrue(rectangulo.contienePunto(50, 30));
    }

    @Test
    public void testContienePuntoAfuera() {
        assertFalse(rectangulo.contienePunto(200, 200));
    }

    @Test
    public void testMoverHorizontalPositivo() {
        rectangulo.moverHorizontal(20);
        assertEquals(30.0, rectangulo.getX1(), 0.01);
        assertEquals(130.0, rectangulo.getX2(), 0.01);
    }

    @Test
    public void testMoverHorizontalNegativo() {
        rectangulo.moverHorizontal(-5);
        assertEquals(5.0, rectangulo.getX1(), 0.01);
        assertEquals(105.0, rectangulo.getX2(), 0.01);
    }

    @Test
    public void testMoverVerticalPositivo() {
        rectangulo.moverVertical(10);
        assertEquals(20.0, rectangulo.getY1(), 0.01);
        assertEquals(70.0, rectangulo.getY2(), 0.01);
    }

    @Test
    public void testMoverVerticalNegativo() {
        rectangulo.moverVertical(-5);
        assertEquals(5.0, rectangulo.getY1(), 0.01);
        assertEquals(55.0, rectangulo.getY2(), 0.01);
    }

    @Test
    public void testToString() {
        String resultado = rectangulo.toString();
        assertTrue(resultado.contains("10.0"));
        assertTrue(resultado.contains("110.0"));
    }
}