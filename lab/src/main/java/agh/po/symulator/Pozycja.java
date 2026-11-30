package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public void aktualizujPozycje(double deltaX, double deltaY){
        x = deltaX;
        y = deltaY;
    }

    public void przemiesc(double deltat, int V, Pozycja cel) {
        while (true) {
            if (cel != null) {
                double odleglosc = Math.sqrt(Math.pow(cel.x - x, 2) + Math.pow(cel.y - y, 2));
                double dx = V * deltat * (cel.x - x) / odleglosc;
                double dy = V * deltat * (cel.y - y) / odleglosc;
            }
        }
    }

    public String getPozycja(){
        return "Aktualna pozycja: x = " + x + ", y= " + y;
    }

    public Pozycja(double x, double y){
        this.x=x;
        this.y=y;
    }

}
