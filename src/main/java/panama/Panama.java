package panama;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import panama.view.MenuView;

public class Panama extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Jeu de dés Panama");
        stage.setScene(new Scene(new MenuView(stage), 600, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
