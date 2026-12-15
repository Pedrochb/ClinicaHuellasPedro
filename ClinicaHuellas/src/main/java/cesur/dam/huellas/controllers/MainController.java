package cesur.dam.huellas.controllers;

import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.service.ClinicaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> cNombre;
    @FXML
    private TableColumn<Mascota, String> cEspecie;
    @FXML
    private TableColumn<Mascota, String> cDueno;
    @FXML
    private Label lblVisibles;

    private final ClinicaService service;

    public MainController(ClinicaService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cNombre.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombre()));
        cEspecie.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getEspecie()));
        cDueno.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombreDueno()));


        refrescarTabla();
    }

    private void refrescarTabla() {
        tablaMascotas.getItems().setAll(service.getMascotas());
        lblVisibles.setText("Total visibles: " + tablaMascotas.getItems().size() + " de " + service.getMascotas().size());
    }
}