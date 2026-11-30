package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiesc() {
        Pozycja start = new Pozycja(0.0,0.0);
        Pozycja cel = new Pozycja(5.0, 10.0);
        start.przemiesc(0.1, 500, cel);

    }
}