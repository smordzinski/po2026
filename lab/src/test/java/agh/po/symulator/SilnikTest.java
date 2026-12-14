package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SilnikTest {

    Silnik silnik = new Silnik("benzynowy",500,5000,6000);

    @Test
    public void zwiekszObroty() {
        silnik.uruchom();
        assertEquals(800, silnik.getObroty());

        silnik.zwiekszObroty();
        assertEquals(1300, silnik.getObroty());

        for (int i=0; i<20; i++) {
            silnik.zwiekszObroty();
        }
        assertEquals(6000, silnik.getObroty());
        silnik.zatrzymaj();
    }

    @Test
    public void zmniejszObroty() {
        silnik.uruchom();
        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty());

        for(int i=0; i<5; i++) {
            silnik.zwiekszObroty();
        }
        silnik.zmniejszObroty();
        assertEquals(2800, silnik.getObroty());
    }
}