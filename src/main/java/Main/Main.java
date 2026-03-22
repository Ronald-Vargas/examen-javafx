package Main;

import GUI.VistaPrincipal;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        VistaPrincipal vista = new VistaPrincipal();
        vista.mostrar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }



}
