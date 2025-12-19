package panama.view;

import javafx.scene.media.AudioClip;

public class SoundPlayer {

    private static final AudioClip rollSound =
        new AudioClip(SoundPlayer.class
            .getResource("/sounds/roll.wav")
            .toExternalForm());

    public static void playRoll() {
        rollSound.play();
    }
}