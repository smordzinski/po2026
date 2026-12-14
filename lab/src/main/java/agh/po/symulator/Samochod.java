package agh.po.symulator;

public class Samochod {
    private static final double A = 0.01;

    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    Pozycja pozycja;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
    }

    public double getAktualnaPredkosc() {
        return A * silnik.getObroty() * skrzynia.getAktualnePrzelozenie();
    }

    public void wykonajKrokRuchu(double dt, Pozycja cel) {
        double v = getAktualnaPredkosc();
        pozycja.przemiesc(dt, v, cel);
    }

    public static void main(String[] args) {
        Sprzeglo cierne = new Sprzeglo("cierne", 10, 1500);
        SkrzyniaBiegow manualna = new SkrzyniaBiegow("manualna", 40, 7000);
        Silnik diesel = new Silnik("diesel", 140, 3000, 5000);
        Pozycja wspolrzedne = new Pozycja();

        manualna.sprzeglo = cierne;

        Samochod opel = new Samochod(diesel, manualna, wspolrzedne);
        opel.wlacz();
        manualna.sprzeglo.wcisnij();
        manualna.ustawBieg(4);
        System.out.println("Aktualny bieg: " + opel.skrzynia.getAktualnyBieg());
        try {
            opel.skrzynia.zmniejszBieg();
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu.");
        }
        System.out.println("Aktualny bieg: " + opel.skrzynia.getAktualnyBieg());
        System.out.println("Stan sprzegla: " + cierne.getStanSprzegla());
        manualna.sprzeglo.zwolnij();
        System.out.println("Stan sprzegla: " + cierne.getStanSprzegla());
        opel.wylacz();
    }
}
