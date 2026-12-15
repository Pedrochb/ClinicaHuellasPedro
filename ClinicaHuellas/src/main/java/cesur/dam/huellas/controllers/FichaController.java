package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.common.Formato;
import cesur.dam.huellas.common.SceneNavigator;
import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import cesur.dam.huellas.service.ClinicaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    @FXML
    private Label lblNombre;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private Label lblTotal;
    @FXML
    private TableView<Visita> tblHistorialVisitas;
    @FXML
    private TableColumn<Visita, String> cFecha;
    @FXML
    private TableColumn<Visita, String> cMotivo;
    @FXML
    private TableColumn<Visita, String> cImporte;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;
    @FXML
    private Label lblError;

    private final ClinicaService service;
    private Mascota mascota;

    public FichaController(ClinicaService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cFecha.setCellValueFactory(row -> new SimpleStringProperty(Formato.fecha(row.getValue().getFecha())));
        cMotivo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory(row -> new SimpleStringProperty(Formato.euros(row.getValue().getImporte())));

        dpFecha.setValue(LocalDate.now());

        if (AppContext.getInstance().getDatos().containsKey("mascota")) {
            mascota = (Mascota) AppContext.getInstance().get("mascota");
            lblNombre.setText(mascota.getNombre());
            lblEspecie.setText(mascota.getEspecie());
            lblNacimiento.setText(Formato.fecha(mascota.getFechaNacimiento()));
            lblDueno.setText(mascota.getNombreDueno());
            lblTelefono.setText(mascota.getTelefonoDueno().isEmpty() ? "—" : mascota.getTelefonoDueno());
            tblHistorialVisitas.getItems().setAll(mascota.getVisitas());
            refrescarTotales();
        }
    }

    private void refrescarTotales() {
        lblUltimaVisita.setText(Formato.fecha(mascota.getUltimaVisita()));
        lblTotal.setText(Formato.euros(mascota.getTotalFacturado()));
    }

    @FXML
    public void registrarVisita(ActionEvent actionEvent) {
        LocalDate fecha = dpFecha.getValue();
        String motivo = txtMotivo.getText().trim();

        if (fecha == null || motivo.isEmpty()) {
            error("* La fecha y el motivo son obligatorios");
            return;
        }
        if (fecha.isAfter(LocalDate.now())) {
            error("* La fecha no puede ser futura");
            return;
        }

        BigDecimal importe;
        try {
            importe = new BigDecimal(txtImporte.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            error("* El importe debe ser un número (ej. 35,00)");
            return;
        }
        if (importe.compareTo(BigDecimal.ZERO) <= 0) {
            error("* El importe debe ser mayor que 0");
            return;
        }

        service.registrarVisita(mascota, fecha, motivo, importe);
        tblHistorialVisitas.getItems().setAll(mascota.getVisitas());
        refrescarTotales();

        lblError.setVisible(false);
        lblError.setManaged(false);
        dpFecha.setValue(LocalDate.now());
        txtMotivo.clear();
        txtImporte.clear();
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Huellas - Gestión de Mascotas y Visitas");
    }

    private void error(String mensaje) {
        lblError.setText(mensaje);
        lblError.setVisible(true);
        lblError.setManaged(true);
    }
}
