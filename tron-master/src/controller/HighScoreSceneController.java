package controller;

import javafx.collections.FXCollections;
import model.score.HighScoreEntry;
import model.score.HighScoreService;
import view.HighScoreSceneView;

import java.util.List;

public class HighScoreSceneController {

    private final AppController appController;
    private final HighScoreSceneView view;
    private final HighScoreService service;

    public HighScoreSceneController(AppController appController, HighScoreSceneView view) {
        this.appController = appController;
        this.view = view;
        this.service = new HighScoreService();

        loadScores();
        attachHandlers();
    }

    private void loadScores() {
        List<HighScoreEntry> topScores = service.getTopScores(10);
        view.getTableView().setItems(FXCollections.observableArrayList(topScores));
    }

    private void attachHandlers() {
        view.getBackButton().setOnAction(e -> appController.showMainMenu());
    }
}
