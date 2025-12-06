package controller;

import util.GameMode;
import view.PlayMenuView;

public class PlayMenuController {

    private final AppController appController;
    private final PlayMenuView view;

    public PlayMenuController(AppController appController, PlayMenuView view) {
        this.appController = appController;
        this.view = view;
        attachHandlers();
    }

    private void attachHandlers() {
        view.getTwoPlayerButton().setOnAction(
                e -> appController.startGame(GameMode.TWO_PLAYER)
        );

        view.getStoryModeButton().setOnAction(
                e -> appController.startGame(GameMode.STORY)
        );

        view.getSurvivalModeButton().setOnAction(
                e -> appController.startGame(GameMode.SURVIVAL)
        );

        view.getBackButton().setOnAction(
                e -> appController.showMainMenu()
        );
    }
}
