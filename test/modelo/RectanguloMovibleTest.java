package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class RectanguloMovibleTest {

    private RectanguloMovible rm;

    @Before
    public void setUp() {
        rm = new RectanguloMovible(2, 10, 10, 110, 60);
    }

    @Test
    public void testGetVelocidad() {
        assertEquals(2, rm.getVelocidad());
    }

    @Test
    public void testMoverHorizontalSinVeces() {
        rm.moverHorizontal(10);
        assertEquals(30.0, rm.getX1(), 0.01);
        assertEquals(130.0, rm.getX2(), 0.01);
    }

    @Test
    public void testMoverHorizontalConVeces() {
        rm.moverHorizontal(10, 3);
        assertEquals(70.0, rm.getX1(), 0.01);
        assertEquals(170.0, rm.getX2(), 0.01);
    }

    @Test
    public void testToStringContieneVelocidad() {
        String resultado = rm.toString();
        assertTrue(resultado.contains("2"));
        assertTrue(resultado.contains("10.0"));
    }

    @Test
    public void testSetVelocidad() {
        rm.setVelocidad(5);
        assertEquals(5, rm.getVelocidad());
    }
}