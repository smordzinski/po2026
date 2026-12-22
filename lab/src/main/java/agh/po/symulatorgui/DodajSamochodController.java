package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {
    @FXML public TextField modelTextField;
    @FXML public TextField nrRejestracyjnyTextField;
    @FXML public ComboBox<RodzajSilnika> silnikComboBox;
    @FXML public ComboBox<Integer> biegiComboBox;
    @FXML public Button confirmButton;
    @FXML public Button cancelButton;

    private SamochodController mainController;

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize() {
        silnikComboBox.getItems().addAll(RodzajSilnika.values());
        silnikComboBox.getSelectionModel().selectFirst();

        biegiComboBox.getItems().addAll(4, 5, 6);
        biegiComboBox.getSelectionModel().selectFirst();
    }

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

        @Override
        public String toString() { return nazwa; }
    }

    @FXML
    public void onConfirmButton() {
        String model = modelTextField.getText().trim();
        String nrRej = nrRejestracyjnyTextField.getText().trim();
        RodzajSilnika rodzajSilnika = silnikComboBox.getValue();
        Integer iloscBiegow = biegiComboBox.getValue();

        if (model.isEmpty()){
            pokazBlad("Podaj model samochodu.");
            return;
        }

        if (nrRej.isEmpty()){
            pokazBlad("Podaj numer rejestracyjny.");
            return;
        }

        if (mainController.czyIstniejeNrRej(nrRej)){
            pokazBlad("Samochod o numerze rejestracyjnym \"" + nrRej + "\" już istnieje.");
            return;
        }

        if (rodzajSilnika == null || iloscBiegow == null){
            pokazBlad("Wybierz silnik i liczbę biegów.");
            return;
        }

        Silnik silnik = rodzajSilnika.utworz();
        Sprzeglo sprzeglo = new Sprzeglo("Standardowe", 10, 1500);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manualna " + iloscBiegow + "-biegowa", 40, 6000, sprzeglo, iloscBiegow);
        Samochod nowy = new Samochod(silnik, skrzynia, new Pozycja(), model, nrRej);

        mainController.dodajSamochod(nowy);
        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    @FXML
    public void onCancelButton() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }

    private void pokazBlad(String wiadomosc){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd!");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
