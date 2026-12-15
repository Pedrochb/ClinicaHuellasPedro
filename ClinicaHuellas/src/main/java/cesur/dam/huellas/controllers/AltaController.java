package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.SceneNavigator;
import cesur.dam.huellas.service.ClinicaService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class AltaController implements Initializable {

    @FXML
    private TextField txtNombre;
    @FXML
    private Label lblErrorNombre;
    @FXML
    private ComboBox<String> cmbEspecie;
    @FXML
    private Label lblErrorEspecie;
    @FXML
    private DatePicker dpNacimiento;
    @FXML
    private TextField txtNombreDueno;
    @FXML
    private Label lblErrorDueno;
    @FXML
    private TextField txtTelefonoDueno;

    private final ClinicaService service;

    public AltaController(ClinicaService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cmbEspecie.getItems().addAll("Perro", "Gato", "Conejo", "Ave");
        for (String especie : service.especies()) {
            if (!cmbEspecie.getItems().contains(especie)) {
                cmbEspecie.getItems().add(especie);
            }
        }

        txtTelefonoDueno.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                txtTelefonoDueno.setText(newValue.replaceAll("\\D", ""));
            }
        });
    }

    @FXML
    public void guardar(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String especie = cmbEspecie.getEditor().getText().trim();
        String dueno = txtNombreDueno.getText().trim();

        mostrar(lblErrorNombre, nombre.isEmpty());
        mostrar(lblErrorEspecie, especie.isEmpty());
        mostrar(lblErrorDueno, dueno.isEmpty());

        if (nombre.isEmpty() || especie.isEmpty() || dueno.isEmpty()) {
            return;
        }

        service.crearMascota(nombre, especie, dpNacimiento.getValue(), dueno, txtTelefonoDueno.getText());
        volver();
    }

    @FXML
    public void cancelar(ActionEvent actionEvent) {
        volver();
    }

    private void mostrar(Label etiqueta, boolean visible) {
        etiqueta.setVisible(visible);
        etiqueta.setManaged(visible);
    }

    private void volver() {
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Huellas - Gestión de Mascotas y Visitas");
    }
}
