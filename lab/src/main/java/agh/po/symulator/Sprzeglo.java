package agh.po.symulator;

public class Sprzeglo extends Komponent{
    private boolean stanSprzegla;

    public boolean getStanSprzegla() {
        return stanSprzegla;
    }

    public void wcisnijSprzeglo(){
        stanSprzegla = true;
    }

    public void zwolnijSprzeglo(){
        stanSprzegla = false;
    }

    public Sprzeglo(String nazwa, int waga, float cena){
        super(nazwa, waga, cena);
        this.stanSprzegla = false;
    }
}
