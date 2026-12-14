package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void zwiekszBieg() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Cierne", 15, 500);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manualna", 40, 2000);
        skrzynia.sprzeglo = sprzeglo;

        assertThrows(Exception.class, () -> skrzynia.zwiekszBieg());

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktualnyBieg());

        skrzynia.ustawBieg(6);
        assertEquals(6, skrzynia.getAktualnyBieg());
    }

    @Test
    public void zmniejszBieg() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", 15, 500);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40, 2000);
        skrzynia.sprzeglo = sprzeglo;

        assertThrows(Exception.class, () -> skrzynia.zmniejszBieg());

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());
    }
}