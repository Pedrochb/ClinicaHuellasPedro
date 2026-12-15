package cesur.dam.huellas.controllers;

import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.service.ClinicaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ChoiceBox<String> choiceEspecie;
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


        cargarEspecies();
        refrescarTabla();

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> refrescarTabla());
        choiceEspecie.valueProperty().addListener((observable, oldValue, newValue) -> refrescarTabla());
    }

    private void cargarEspecies() {
        choiceEspecie.getItems().add("Todos");
        choiceEspecie.getItems().addAll(service.especies());
        choiceEspecie.setValue("Todos");
    }

    private void refrescarTabla() {
        tablaMascotas.getItems().setAll(service.buscar(txtBuscar.getText(), choiceEspecie.getValue()));
        lblVisibles.setText("Total visibles: " + tablaMascotas.getItems().size() + " de " + service.getMascotas().size());
    }
}