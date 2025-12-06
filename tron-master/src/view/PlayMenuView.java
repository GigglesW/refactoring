package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class PlayMenuView extends VBox {

    private final Button twoPlayerButton = new Button("Two Player");
    private final Button storyModeButton = new Button("Story Mode");
    private final Button survivalModeButton = new Button("Survival Mode");
    private final Button backButton = new Button("Back");

    public PlayMenuView() {
        setSpacing(15);
        setPadding(new Insets(40));
        setAlignment(Pos.CENTER);

        getChildren().addAll(
                twoPlayerButton,
                storyModeButton,
                survivalModeButton,
                backButton
        );
    }

    public Button getTwoPlayerButton() {
        return twoPlayerButton;
    }

    public Button getStoryModeButton() {
        return storyModeButton;
    }

    public Button getSurvivalModeButton() {
        return survivalModeButton;
    }

    public Button getBackButton() {
        return backButton;
    }
}
