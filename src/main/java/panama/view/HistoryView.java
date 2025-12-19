package panama.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import panama.data.HistoryManager;

public class HistoryView extends VBox {

    public HistoryView(Stage stage) {
        setSpacing(10);

        ListView<String> list = new ListView<>();
        list.getItems().addAll(HistoryManager.loadHistory());

        Button back = new Button("Retour");
        back.setOnAction(e ->
            stage.setScene(new Scene(new MenuView(stage), 600, 400))
        );

        getChildren().addAll(list, back);
    }
}






