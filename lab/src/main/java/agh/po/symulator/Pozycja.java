package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Pozycja(double x, double y){
        this.x=x;
        this.y=y;
    }

    public String getPozycja(){
        return "Aktualna pozycja: x = " + x + ", y= " + y;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public void przemiesc(double dt, double v, Pozycja cel) {
        if(cel == null) {
            return;
        }

        double dx = cel.getX() - x;
        double dy = cel.getY() - y;
        double odleglosc = Math.sqrt(dx*dx + dy*dy);
        double krok = v*dt;

        if(odleglosc <= krok) {
            x = cel.getX();
            y = cel.getY();
        } else {
            x += krok*(dx/odleglosc);
            y += krok*(dy/odleglosc);
        }
    }

    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        double eps = 1e-3;
        return Math.abs(this.x - inna.x) < eps && Math.abs(this.y - inna.y) < eps;
    }
}
