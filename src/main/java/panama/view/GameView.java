package panama.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import panama.data.HistoryManager;
import panama.model.Game;
import panama.model.Die;
import panama.view.MenuView;
import panama.view.SoundPlayer;

public class GameView extends VBox {

    private final Game game = new Game();
    private final Label scoreLabel = new Label("Score : 0");
    private final Button[] diceButtons = new Button[6];

    public GameView(Stage stage) {
        setSpacing(10);

        GridPane grid = new GridPane();
        Button rollBtn = new Button("Lancer");

        rollBtn.setOnAction(e -> {
    SoundPlayer.playRoll();   //  SON
    updateDice(stage);
});

        //  Création des boutons de dés
        for (int i = 0; i < 6; i++) {
            Button btn = new Button("-");
            int index = i;

            btn.setOnAction(e -> {
                game.lockDie(index);
                btn.setDisable(true);
                updateDisplay();
            });

            diceButtons[i] = btn;
            grid.add(btn, i, 0);
        }

        updateDisplay();

        getChildren().addAll(scoreLabel, grid, rollBtn);
    }

    //  Lance les dés encore en jeu
    private void updateDice(Stage stage) {
        game.rollDice();
        updateDisplay();

        //  Fin de partie
        if (game.isFinished()) {
            int score = game.getScore();
            HistoryManager.saveGame(score);
            stage.setScene(new Scene(new MenuView(stage), 600, 400));
        }
    }

    // Mise à jour affichage
    private void updateDisplay() {
        for (int i = 0; i < 6; i++) {
            Die d = game.getDice().get(i);
            diceButtons[i].setText(String.valueOf(d.getValue()));
            diceButtons[i].setDisable(d.isLocked());
        }
        scoreLabel.setText("Score : " + game.getScore());
    }
}