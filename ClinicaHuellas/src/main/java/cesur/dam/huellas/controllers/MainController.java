package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.Dialogos;
import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.service.ClinicaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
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
    private Button btnBaja;
    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> cNombre;
    @FXML
    private TableColumn<Mascota, String> cEspecie;
    @FXML
    private TableColumn<Mascota, String> cDueno;
    @FXML
    private Label lblSeleccion;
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

        btnBaja.disableProperty().bind(tablaMascotas.getSelectionModel().selectedItemProperty().isNull());

        cargarEspecies();
        refrescarTabla();

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> refrescarTabla());
        choiceEspecie.valueProperty().addListener((observable, oldValue, newValue) -> refrescarTabla());

        tablaMascotas.getSelectionModel().selectedItemProperty().addListener((observable, oldSelection, newSelection) -> {
            if (newSelection == null) {
                lblSeleccion.setText("Ninguna mascota seleccionada");
            } else {
                lblSeleccion.setText("Seleccionado: " + newSelection.getNombre() + " (" + newSelection.getEspecie()
                        + ") - Propietario: " + newSelection.getNombreDueno());
            }
        });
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

    @FXML
    public void bajaMascota(ActionEvent actionEvent) {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            return;
        }
        boolean confirmado = Dialogos.confirmar("¿Seguro que quieres dar de baja a " + seleccionada.getNombre()
                + " (" + seleccionada.getEspecie() + ")? Se perderá también su historial de visitas.");
        if (!confirmado) {
            return;
        }
        service.eliminarMascota(seleccionada);

        String especieActual = choiceEspecie.getValue();
        choiceEspecie.getItems().clear();
        cargarEspecies();
        if (choiceEspecie.getItems().contains(especieActual)) {
            choiceEspecie.setValue(especieActual);
        }
        refrescarTabla();
        Dialogos.aviso(Alert.AlertType.INFORMATION, "Mascota dada de baja correctamente.");
    }
}