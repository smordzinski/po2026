package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener{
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

    @FXML public ComboBox<Samochod> samochodComboBox;
    @FXML public Button dodajNowyButton;
    @FXML public Button usunButton;

    @FXML public Pane mapPane;
    @FXML public VBox carBox;
    @FXML public ImageView carImageView;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    private void onWlaczButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }

    @FXML
    private void onWylaczButton() {
        if (samochod == null) return;
        try {
            samochod.wylacz();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onZwiekszBiegButton(){
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onZmniejszBiegButton(){
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onDodajGazuButton() {
        if (samochod == null) return;
        samochod.zwiekszObroty();
    }

    @FXML
    private void onUjmijGazuButton() {
        if (samochod == null) return;
        samochod.zmniejszObroty();
    }

    @FXML
    private void onNacisnijSprzegloButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onZwolnijSprzegloButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    @FXML
    private void onDodajNowyButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    @FXML
    private void onUsunButton() {
        if (samochod == null) return;
        samochody.remove(samochod);
        if (!samochody.isEmpty()) {
            samochodComboBox.getSelectionModel().selectFirst();
            ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem());
        } else {
            ustawAktywny(null);
        }
    }

    @Override
    public void update(){
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        samochodComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

    public boolean czyIstniejeNrRej(String nrRej) {
        for (Samochod s : samochody) {
            if (s.getNrRej().trim().equalsIgnoreCase(nrRej.trim())) {
                return true;
            }
        }
        return false;
    }

    private void refresh() {
        if (samochod == null) {
            modelTextField.clear();
            nrRejestracyjnyTextField.clear();
            wagaSamochoduTextField.clear();
            predkoscTextField.clear();

            skrzyniaNazwaTextField.clear();
            skrzyniaCenaTextField.clear();
            skrzyniaWagaTextField.clear();
            biegTextField.clear();

            silnikNazwaTextField.clear();
            silnikCenaTextField.clear();
            silnikWagaTextField.clear();
            obrotyTextField.clear();

            sprzegloNazwaTextField.clear();
            sprzegloCenaTextField.clear();
            sprzegloWagaTextField.clear();
            sprzegloStanTextField.clear();

            carBox.setVisible(false);
            return;
        }

        carBox.setVisible(true);

        modelTextField.setText(samochod.getModel());
        nrRejestracyjnyTextField.setText(samochod.getNrRej());
        wagaSamochoduTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.valueOf(samochod.getAktualnaPredkosc()));

        skrzyniaNazwaTextField.setText(samochod.getSkrzynia().getNazwa());
        skrzyniaCenaTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        skrzyniaWagaTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));
        biegTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));

        silnikNazwaTextField.setText(samochod.getSilnik().getNazwa());
        silnikCenaTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        silnikWagaTextField.setText(String.valueOf(samochod.getSilnik().getWaga()));
        obrotyTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        sprzegloNazwaTextField.setText(samochod.getSkrzynia().getSprzeglo().getNazwa());
        sprzegloCenaTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getCena()));
        sprzegloWagaTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getWaga()));
        sprzegloStanTextField.setText(samochod.getSkrzynia().getSprzeglo().getStanSprzegla() ? "wciśnięte" : "zwolnione");

        carBox.setTranslateX(samochod.getPozycja().getX());
        carBox.setTranslateY(samochod.getPozycja().getY());
    }

    @FXML
    public void initialize() {
        Sprzeglo sprzeglo1 = new Sprzeglo("Cierne", 10, 1500);
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("Manualna", 40, 7000, sprzeglo1, 6);
        Silnik silnik1 = new Silnik("Diesel", 140, 3000, 5000);
        samochody.add(new Samochod(silnik1, skrzynia1, new Pozycja(), "Opel Mokka X", "TSZ 69439"));

        Sprzeglo sprzeglo2 = new Sprzeglo("Sportowe", 12, 2500);
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Manualna Sport", 35, 9000, sprzeglo2, 6);
        Silnik silnik2 = new Silnik("Benzyna 2.0", 125, 4500, 6500);
        samochody.add(new Samochod(silnik2, skrzynia2, new Pozycja(), "Audi A4", "KR 67890"));

        Sprzeglo sprzeglo3 = new Sprzeglo("Standardowe", 8, 1250);
        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow("6-Biegowa", 38, 6000, sprzeglo3, 6);
        Silnik silnik3 = new Silnik("Benzyna 1.6", 110, 3800, 5500);
        samochody.add(new Samochod(silnik3, skrzynia3, new Pozycja(), "Peugeot 208", "KR 12345"));

        samochodComboBox.setItems(samochody);

        samochodComboBox.setOnAction(event ->
            ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem()));

        samochodComboBox.getSelectionModel().selectFirst();
        ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem());

        mapPane.setOnMouseClicked(event -> {
            if (samochod == null) return;
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });

        refresh();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
