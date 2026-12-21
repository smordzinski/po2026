package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class DodajSamochodController {
    @FXML public TextField modelTextField;
    @FXML public TextField nrRejestracyjnyTextField;
    @FXML public ComboBox silnikComboBox;
    @FXML public ComboBox biegiComboBox;
    @FXML public Button confirmButton;
    @FXML public Button cancelButton;

    public enum RodzajSilnika {
        BENZYNOWY("Benzynowy 1.6", 120, 6000, 6500),
        DIESEL("Diesel 2.0 TDI", 165, 9500, 4500);

        private final String nazwa;
        private final int waga;
        private final float cena;
        private final int maxObroty;

        RodzajSilnika(String nazwa, int waga, float cena, int maxObroty) {
            this.nazwa = nazwa; this.waga = waga;
            this.cena = cena; this.maxObroty = maxObroty;
        }

        public Silnik utworz() { return new Silnik(nazwa, waga, cena, maxObroty); }

        @Override public String toString() { return nazwa; }
    }

    public void onConfirmButton(ActionEvent actionEvent) {
        
    }

    public void onCancelButton(ActionEvent actionEvent) {
        
    }
}
