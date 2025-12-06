package controller;

import view.MainMenuView;

public class MainMenuController {

    private final AppController appController;
    private final MainMenuView view;

    public MainMenuController(AppController appController, MainMenuView view) {
        this.appController = appController;
        this.view = view;
        attachHandlers();
    }

    private void attachHandlers() {
        view.getPlayButton().setOnAction(e -> appController.showPlayMenu());

        view.getHighScoreButton().setOnAction(e -> appController.showHighScores());

        view.getInfoButton().setOnAction(e -> appController.showInfo());

        view.getOptionsButton().setOnAction(e -> appController.showOptions());

        view.getQuitButton().setOnAction(e -> {
            if (view.getScene() != null && view.getScene().getWindow() != null) {
                view.getScene().getWindow().hide();
            }
        });
    }
}
