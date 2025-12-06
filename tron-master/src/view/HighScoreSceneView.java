package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import model.score.HighScoreEntry;

public class HighScoreSceneView extends BorderPane {

    private final TableView<HighScoreEntry> tableView = new TableView<>();
    private final Button backButton = new Button("Back");

    public HighScoreSceneView() {
        Label title = new Label("High Scores");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        HBox topBar = new HBox(title);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(10));

        // 表格列
        TableColumn<HighScoreEntry, String> nameCol = new TableColumn<>("Player");
        nameCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getPlayerName()
        ));
        nameCol.setPrefWidth(200);

        TableColumn<HighScoreEntry, Number> scoreCol = new TableColumn<>("Score");
        scoreCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(
                data.getValue().getScore()
        ));
        scoreCol.setPrefWidth(100);

        TableColumn<HighScoreEntry, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getCreatedAt().toLocalDate().toString()
        ));
        dateCol.setPrefWidth(150);

        tableView.getColumns().addAll(nameCol, scoreCol, dateCol);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        HBox bottomBar = new HBox(backButton);
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setPadding(new Insets(10));

        setTop(topBar);
        setCenter(tableView);
        setBottom(bottomBar);
    }

    public TableView<HighScoreEntry> getTableView() {
        return tableView;
    }

    public Button getBackButton() {
        return backButton;
    }
}
