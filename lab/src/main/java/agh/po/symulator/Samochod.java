package agh.po.symulator;

public class Samochod {
    private static final double A = 0.01;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private String model;
    private String nrRej;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String model, String nrRej){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.model = model;
        this.nrRej = nrRej;
    }

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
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

    public double getAktualnaPredkosc() {
        return A * silnik.getObroty() * skrzynia.getAktualnePrzelozenie();
    }

    public void wykonajKrokRuchu(double dt, Pozycja cel) {
        double v = getAktualnaPredkosc();
        pozycja.przemiesc(dt, v, cel);
    }

    public static void main(String[] args) {
        Sprzeglo cierne = new Sprzeglo("cierne", 10, 1500);
        SkrzyniaBiegow manualna = new SkrzyniaBiegow("manualna", 40, 7000, cierne);
        Silnik diesel = new Silnik("diesel", 140, 3000, 5000);
        Pozycja aktualna = new Pozycja();
        Pozycja cel = new Pozycja(20,20);
        Samochod opel = new Samochod(diesel, manualna, aktualna, "Opel Mokka", "KR 12345");

        opel.wlacz();
        manualna.sprzeglo.wcisnij();
        manualna.ustawBieg(4);
        diesel.zwiekszObroty();
        manualna.sprzeglo.zwolnij();
        while (true){
            opel.wykonajKrokRuchu(0.5, cel);
            System.out.println(opel.pozycja.getPozycja());
            if (aktualna.getX()==cel.getX() && aktualna.getY()==cel.getY()){
                break;
            }
        }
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
