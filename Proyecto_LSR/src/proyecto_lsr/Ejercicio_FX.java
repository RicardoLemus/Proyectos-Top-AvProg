import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Ejercicio_FX extends Application {
    @Override
    public void start(Stage ventana) {
        Label etiqueta = new Label("Hola profersora");
        Button boton = new Button("Magia");

        VBox panel = new VBox(10); // Espaciado entre componentes
        panel.getChildren().addAll(etiqueta, boton);

        Scene escena = new Scene(panel, 400, 300);
        ventana.setTitle("Mi Primera Ventana");
        ventana.setScene(escena);
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}