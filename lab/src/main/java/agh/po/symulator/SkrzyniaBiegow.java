package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;

    Sprzeglo sprzeglo;

    public void zwiekszBieg() throws Exception{
        if(sprzeglo.getStanSprzegla() == false) {
            throw new Exception("Sprzeglo musi byc wcisniete!");
        }

        if (aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception{
        if(sprzeglo.getStanSprzegla() == false) {
            throw new Exception("Sprzeglo musi byc wcisniete!");
        }

        if (aktualnyBieg>0){
            aktualnyBieg--;
        }
    }

    public void ustawBieg(int bieg) throws Exception{
        if(sprzeglo.getStanSprzegla() == false) {
            throw new Exception("Sprzeglo musi byc wcisniete!");
        }

        if (bieg >= 0 && bieg <= iloscBiegow){
            aktualnyBieg = bieg;
        }
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public SkrzyniaBiegow(String nazwa, int waga, float cena){
        super(nazwa, waga, cena);
        this.aktualnyBieg = 0;
        this.iloscBiegow = 6;
    }
}
