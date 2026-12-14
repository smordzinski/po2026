package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiescWStroneCelu() {
        Pozycja obecna = new Pozycja();
        Pozycja cel = new Pozycja(10,50);
        obecna.przemiesc(10,1, cel);

        assertEquals(1.961, obecna.getX(), 0.001);
        assertEquals(9.806, obecna.getY(), 0.001);
    }

    @Test
    public void przemiescDoCelu() {
        Pozycja obecna = new Pozycja();
        Pozycja cel = new Pozycja(5,10);
        obecna.przemiesc(100,1, cel);

        assertEquals(5, obecna.getX(), 0.001);
        assertEquals(10, obecna.getY(), 0.001);
    }

    @Test
    public void przemiescCelNull() {
        Pozycja obecna = new Pozycja();
        obecna.przemiesc(10,1, null);

        assertEquals(0, obecna.getX(), 0.001);
        assertEquals(0, obecna.getY(), 0.001);
    }
}