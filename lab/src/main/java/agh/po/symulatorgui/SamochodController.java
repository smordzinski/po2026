package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class SamochodController {
    @FXML public TextField modelTextField;
    @FXML public TextField nrRejestracyjnyTextField;
    @FXML public TextField wagaSamochoduTextField;
    @FXML public TextField predkoscTextField;
    @FXML public Button wlaczButton;
    @FXML public Button wylaczButton;

    @FXML public TextField skrzyniaNazwaTextField;
    @FXML public TextField skrzyniaCenaTextField;
    @FXML public TextField skrzyniaWagaTextField;
    @FXML public TextField biegTextField;
    @FXML public Button zwiekszBiegButton;
    @FXML public Button zmniejszBiegButton;

    @FXML public TextField silnikNazwaTextField;
    @FXML public TextField silnikCenaTextField;
    @FXML public TextField silnikWagaTextField;
    @FXML public TextField obrotyTextField;
    @FXML public Button dodajGazuButton;
    @FXML public Button ujmijGazuButton;

    @FXML public TextField sprzegloNazwaTextField;
    @FXML public TextField sprzegloCenaTextField;
    @FXML public TextField sprzegloWagaTextField;
    @FXML public TextField sprzegloStanTextField;
    @FXML public Button nacisnijSprzegloButton;
    @FXML public Button zwolnijSprzegloButton;

    @FXML public ComboBox samochodComboBox;
    @FXML public Button dodajNowyButton;
    @FXML public Button usunButton;

    @FXML public Pane mapPane;
    @FXML public VBox carBox;
    @FXML public ImageView carImageView;

    private Sprzeglo sprzeglo = new Sprzeglo("cierne", 10, 1500);
    private SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia manualna", 40, 7000, sprzeglo);
    private Silnik silnik = new Silnik("Diesel", 140, 3000, 5000);
    private Pozycja wspolrzedne = new Pozycja();
    private Samochod samochod = new Samochod(silnik, skrzynia, wspolrzedne, "Opel Mokka X", "TSZ 69439");

    @FXML
    private void onWlaczButton() {
        System.out.println("Włączono");
        samochod.wlacz();
    }

    public void onWylaczButton(ActionEvent actionEvent) {
        System.out.println("Wylączono");
        samochod.wylacz();
    }

    public void onZwiekszBiegButton(ActionEvent actionEvent) {
        
    }

    public void onZmniejszBiegButton(ActionEvent actionEvent) {
        
    }

    public void onDodajGazuButton(ActionEvent actionEvent) {
        
    }

    public void onUjmijGazuButton(ActionEvent actionEvent) {
        
    }

    public void onNacisnijSprzegloButton(ActionEvent actionEvent) {
        
    }

    public void onZwolnijSprzegloButton(ActionEvent actionEvent) {
        
    }

    public void onDodajNowyButton(ActionEvent actionEvent) {
        
    }

    public void onUsunButton(ActionEvent actionEvent) {
        
    }
}
