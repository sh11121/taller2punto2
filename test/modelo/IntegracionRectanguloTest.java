package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class IntegracionRectanguloTest {

    private Rectangulo rectangulo;
    private RectanguloColoreado rc;
    private RectanguloMovible rm;

    @Before
    public void setUp() {
        rectangulo = new Rectangulo(10, 10, 110, 60);
        rc = new RectanguloColoreado("Rojo", 10, 10, 110, 60);
        rm = new RectanguloMovible(2, 10, 10, 110, 60);
    }

    // ── Integracion Herencia ──

    @Test
    public void testRectanguloColoreadoEsRectangulo() {
        assertTrue(rc instanceof Rectangulo);
    }

    @Test
    public void testRectanguloMovibleEsRectangulo() {
        assertTrue(rm instanceof Rectangulo);
    }

    // ── Integracion calcularArea con escala ──

    @Test
    public void testAreaNormalVsAreaEscalada() {
        double areaNormal = rc.calcularArea();
        double areaEscalada = rc.calcularArea(2);
        assertEquals(areaEscalada, areaNormal * 4, 0.01);
    }

    // ── Integracion mover y contienePunto ──

    @Test
    public void testMoverHorizontalYVerificarPunto() {
        rectangulo.moverHorizontal(50);
        assertFalse(rectangulo.contienePunto(30, 30));
        assertTrue(rectangulo.contienePunto(80, 30));
    }

    @Test
    public void testMoverVerticalYVerificarPunto() {
        rectangulo.moverVertical(50);
        assertFalse(rectangulo.contienePunto(50, 30));
        assertTrue(rectangulo.contienePunto(50, 80));
    }

    // ── Integracion escala y area ──

    @Test
    public void testEscalarYCalcularArea() {
        rectangulo.cambiarEscala(2);
        assertEquals(20000.0, rectangulo.calcularArea(), 0.01);
    }

    @Test
    public void testEscalarYContienePunto() {
        rectangulo.cambiarEscala(2);
        assertTrue(rectangulo.contienePunto(150, 80));
    }

    // ── Integracion RectanguloMovible velocidad ──

    @Test
    public void testMovibleVelocidadAfectaMovimiento() {
        rm.moverHorizontal(10);
        assertEquals(30.0, rm.getX1(), 0.01);
    }

    @Test
    public void testMovibleMoverVariasVeces() {
        rm.moverHorizontal(10, 3);
        double rmX1 = rm.getX1();
        rectangulo.moverHorizontal(10);
        rectangulo.moverHorizontal(10);
        rectangulo.moverHorizontal(10);
        assertNotEquals(rmX1, rectangulo.getX1(), 0.01);
    }

    // ── Integracion toString con herencia ──

    @Test
    public void testToStringColoreadoContieneAtributosBase() {
        String resultado = rc.toString();
        assertTrue(resultado.contains("10.0"));
        assertTrue(resultado.contains("Rojo"));
    }

    @Test
    public void testToStringMovibleContieneAtributosBase() {
        String resultado = rm.toString();
        assertTrue(resultado.contains("10.0"));
        assertTrue(resultado.contains("2"));
    }
}