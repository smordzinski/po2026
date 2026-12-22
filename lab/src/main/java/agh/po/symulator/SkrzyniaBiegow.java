package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;

    Sprzeglo sprzeglo;

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public void zwiekszBieg() throws Exception{
        if(!sprzeglo.getStanSprzegla()) {
            throw new Exception("Sprzeglo musi byc wcisniete!");
        }

        if (aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception{
        if(!sprzeglo.getStanSprzegla()) {
            throw new Exception("Sprzeglo musi byc wcisniete!");
        }

        if (aktualnyBieg>0){
            aktualnyBieg--;
        }
    }

    public void ustawBieg(int bieg) throws Exception{
        if(!sprzeglo.getStanSprzegla()) {
            throw new Exception("Sprzeglo musi byc wcisniete!");
        }

        if (bieg >= 0 && bieg <= iloscBiegow){
            aktualnyBieg = bieg;
        }
    }

    public double getAktualnePrzelozenie() {
        if (sprzeglo != null && sprzeglo.getStanSprzegla()) {
            return 0.0;
        }

        switch (aktualnyBieg) {
            case 1:
                return 0.2;
            case 2:
                return 0.4;
            case 3:
                return 0.6;
            case 4:
                return 0.8;
            case 5:
                return 1.0;
            case 6:
                return 1.2;
            default:
                return 0.0;
        }
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public SkrzyniaBiegow(String nazwa, int waga, float cena, Sprzeglo sprzeglo, int iloscBiegow){
        super(nazwa, waga, cena);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }
}
