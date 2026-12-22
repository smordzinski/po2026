package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread{
    private static final double A = 0.01;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private String model;
    private String nrRej;
    private volatile Pozycja cel;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String model, String nrRej){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.model = model;
        this.nrRej = nrRej;
        setDaemon(true);
        start();
    }

    private final List<SamochodListener> listeners = new
    ArrayList<>();

    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l) { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void wlacz(){
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() throws Exception{
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przemiesc(dt, getAktualnaPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public void zwiekszObroty(){
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty(){
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception{
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception{
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void ustawBieg(int bieg) throws Exception{
        skrzynia.ustawBieg(bieg);
        notifyListeners();
    }

    public void wcisnijSprzeglo(){
        skrzynia.getSprzeglo().wcisnijSprzeglo();
        notifyListeners();
    }

    public void zwolnijSprzeglo(){
        skrzynia.getSprzeglo().zwolnijSprzeglo();
        notifyListeners();
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public double getAktualnaPredkosc() {
        return A * silnik.getObroty() * skrzynia.getAktualnePrzelozenie();
    }

    public String getModel() {
        return model;
    }

    public String getNrRej() {
        return nrRej;
    }

    public int getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public String toString() {
        return model + " (" + nrRej + ")";
    }

    public static void main(String[] args) {
        Sprzeglo cierne = new Sprzeglo("cierne", 10, 1500);
        SkrzyniaBiegow manualna = new SkrzyniaBiegow("manualna", 40, 7000, cierne, 6);
        Silnik diesel = new Silnik("diesel", 140, 3000, 5000);
        Pozycja aktualna = new Pozycja();
        Samochod opel = new Samochod(diesel, manualna, aktualna, "Opel Mokka", "KR 12345");

        opel.wlacz();
        manualna.sprzeglo.wcisnijSprzeglo();
        try{
            opel.zwiekszBieg();
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu.");
        }
        diesel.zwiekszObroty();
        manualna.sprzeglo.zwolnijSprzeglo();
        System.out.println("Aktualny bieg: " + opel.skrzynia.getAktualnyBieg());
        try {
            opel.skrzynia.zmniejszBieg();
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu.");
        }
        System.out.println("Aktualny bieg: " + opel.skrzynia.getAktualnyBieg());
        System.out.println("Stan sprzegla: " + cierne.getStanSprzegla());
        manualna.sprzeglo.zwolnijSprzeglo();
        System.out.println("Stan sprzegla: " + cierne.getStanSprzegla());
        try {
            opel.wylacz();
        } catch (Exception e) {
            System.out.println("Sprzeglo musi byc wcisniete!");
        }
    }
}
