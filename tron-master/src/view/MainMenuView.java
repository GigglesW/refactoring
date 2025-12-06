package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class MainMenuView extends VBox {

    private final Button playButton = new Button("Play");
    private final Button highScoreButton = new Button("High Scores");
    private final Button infoButton = new Button("Info");
    private final Button optionsButton = new Button("Options");
    private final Button quitButton = new Button("Quit");

    public MainMenuView() {
        setSpacing(15);
        setPadding(new Insets(40));
        setAlignment(Pos.CENTER);

        getChildren().addAll(
                playButton,
                highScoreButton,
                infoButton,
                optionsButton,
                quitButton
        );
    }

    public Button getPlayButton() {
        return playButton;
    }

    public Button getHighScoreButton() {
        return highScoreButton;
    }

    public Button getInfoButton() {
        return infoButton;
    }

    public Button getOptionsButton() {
        return optionsButton;
    }

    public Button getQuitButton() {
        return quitButton;
    }
}
