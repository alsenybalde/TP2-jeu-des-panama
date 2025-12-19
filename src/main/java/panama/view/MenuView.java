package panama.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuView extends VBox {

    public MenuView(Stage stage) {
        setSpacing(15);

        Button play = new Button("Jouer");
        Button history = new Button("Historique");

        play.setOnAction(e ->
            stage.setScene(new Scene(new GameView(stage), 600, 400))
        );

        history.setOnAction(e ->
            stage.setScene(new Scene(new HistoryView(stage), 600, 400))
        );

        getChildren().addAll(play, history);
    }
}