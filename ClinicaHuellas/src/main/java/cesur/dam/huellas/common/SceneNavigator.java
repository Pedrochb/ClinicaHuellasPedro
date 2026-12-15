package cesur.dam.huellas.common;

import cesur.dam.huellas.AppHuellas;
import cesur.dam.huellas.controllers.AltaController;
import cesur.dam.huellas.controllers.FichaController;
import cesur.dam.huellas.controllers.MainController;
import cesur.dam.huellas.service.ClinicaService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;

    private static final ClinicaService service = new ClinicaService();

    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    public static Stage getStage() {
        return stage;
    }

    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(AppHuellas.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main-view.fxml":  return new MainController(service);
                case "alta-view.fxml":  return new AltaController(service);
                case "ficha-view.fxml": return new FichaController(service);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
