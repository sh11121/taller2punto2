package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class RectanguloColoreadoTest {

    private RectanguloColoreado rc;

    @Before
    public void setUp() {
        rc = new RectanguloColoreado("Rojo", 10, 10, 110, 60);
    }

    @Test
    public void testGetColor() {
        assertEquals("Rojo", rc.getColor());
    }

    @Test
    public void testCalcularAreaSinEscala() {
        assertEquals(5000.0, rc.calcularArea(), 0.01);
    }

    @Test
    public void testCalcularAreaConEscala() {
        assertEquals(20000.0, rc.calcularArea(2), 0.01);
    }

    @Test
    public void testToStringContieneColor() {
        String resultado = rc.toString();
        assertTrue(resultado.contains("Rojo"));
        assertTrue(resultado.contains("10.0"));
    }

    @Test
    public void testSetColor() {
        rc.setColor("Azul");
        assertEquals("Azul", rc.getColor());
    }
}