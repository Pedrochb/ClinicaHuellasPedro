package cesur.dam.huellas;

import cesur.dam.huellas.common.SceneNavigator;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class AppHuellas extends Application {

    @Override
    public void start(Stage stage) {
        stage.getIcons().add(new Image(AppHuellas.class.getResource("icono.png").toExternalForm()));
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Huellas - Gestión de Mascotas y Visitas");
        stage.show();
    }
}
