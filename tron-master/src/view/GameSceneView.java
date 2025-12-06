package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class GameSceneView extends BorderPane {

    private final Canvas gameCanvas = new Canvas(600, 600);

    private final Label modeLabel = new Label("Mode: ");
    private final Label scoreLabel = new Label("Score: 0");
    private final Label statusLabel = new Label("Status: Playing");

    private final Button pauseButton = new Button("Pause");
    private final Button resumeButton = new Button("Resume");
    private final Button resetButton = new Button("Reset");   // ✅ 新增
    private final Button backButton = new Button("Back");

    public GameSceneView() {
        // 顶部栏
        HBox topBar = new HBox(20, modeLabel, scoreLabel, statusLabel);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        // 底部按钮栏（记得把 resetButton 加进来）
        HBox bottomBar = new HBox(20, pauseButton, resumeButton, resetButton, backButton);
        bottomBar.setPadding(new Insets(10));
        bottomBar.setAlignment(Pos.CENTER);

        setTop(topBar);
        setCenter(gameCanvas);
        setBottom(bottomBar);
    }

    // ===== 对外暴露组件 getter，给 Controller 用 =====

    public Canvas getGameCanvas() {
        return gameCanvas;
    }

    public Button getPauseButton() {
        return pauseButton;
    }

    public Button getResumeButton() {
        return resumeButton;
    }

    public Button getResetButton() {          // ✅ 新增
        return resetButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setModeText(String text) {
        modeLabel.setText("Mode: " + text);
    }

    public void setScoreText(String text) {
        scoreLabel.setText("Score: " + text);
    }

    public void setStatusText(String text) {
        statusLabel.setText("Status: " + text);
    }
}
