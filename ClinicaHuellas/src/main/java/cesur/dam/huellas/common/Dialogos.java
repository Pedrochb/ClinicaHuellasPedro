package cesur.dam.huellas.common;

import cesur.dam.huellas.AppHuellas;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class Dialogos {

    private static Alert crear(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.initOwner(SceneNavigator.getStage());
        alert.setTitle("Clínica Huellas");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.getDialogPane().getStylesheets().add(AppHuellas.class.getResource("style.css").toExternalForm());
        alert.getDialogPane().getStyleClass().add("root-pane");
        return alert;
    }

    public static void aviso(Alert.AlertType tipo, String mensaje) {
        crear(tipo, mensaje).showAndWait();
    }

    public static boolean confirmar(String mensaje) {
        Optional<ButtonType> resultado = crear(Alert.AlertType.CONFIRMATION, mensaje).showAndWait();
        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }
}
