package controller;

import controller.state.GameState;
import controller.state.PlayingState;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import model.GameResult;
import model.HumanPlayer;
import model.Player;
import model.Position;
import model.ai.HumanControlStrategy;
import model.map.TronMap;
import model.modefactory.*;
import model.score.HighScoreService;
import util.Direction;
import util.GameMode;
import view.GameSceneView;

import java.util.List;

public class GameSceneController {

    private final AppController appController;
    private final GameSceneView view;
    private final GameMode mode;
    private final HighScoreService highScoreService = new HighScoreService();

    private boolean gameOverHandled = false;
    private GameState currentState;

    // ===== Model 部分 =====
    private TronMap tronMap;
    private HumanPlayer player1;
    private Player player2; // 可能是人，也可能是 AI

    // 键盘策略
    private HumanControlStrategy p1Strategy;
    private HumanControlStrategy p2Strategy; // 如果是 AI，这里会是 null

    // ===== Loop 状态 =====
    private AnimationTimer gameLoop;
    private boolean running = false;
    private long lastFrameTime = 0L;

    // 绘制参数
    private final int cellSize = 2;
    private final int stepSize = 2;

    public GameSceneController(AppController appController, GameSceneView view, GameMode mode) {
        this.appController = appController;
        this.view = view;
        this.mode = mode;

        initSessionFromFactory();
        initView();
        attachHandlers();
        initGameLoop();
        startGame();

        // 初始化为 Playing 状态（一定要在最后）
        this.currentState = new PlayingState(this);
    }

    public void setCurrentState(GameState newState) {
        this.currentState = newState;
    }

    // === 初始化 Session (这里使用了新的工厂逻辑) ===
    private void initSessionFromFactory() {
        int mapWidth = 600;
        int mapHeight = 600;

        GameModeFactory factory = createFactoryForMode(mode);
        GameSession session = factory.createSession(mapWidth, mapHeight);

        this.tronMap = session.getMap();

        // 使用你统一后的 Getter
        this.player1 = session.getPlayer1();
        this.p1Strategy = session.getStrategy1();

        this.player2 = session.getPlayer2();
        this.p2Strategy = session.getStrategy2(); // 如果是 AI 模式，这里得到 null
    }

    // === 工厂选择器 ===
    private GameModeFactory createFactoryForMode(GameMode mode) {
        switch (mode) {
            case TWO_PLAYER:
                // 双人模式 -> 两个人类
                return new TwoHumanModeFactory(stepSize);
            case STORY:
                // 故事模式 -> 人 vs AI
                return new StoryModeFactory(stepSize);
            case SURVIVAL:
                return new SurvivalModeFactory(stepSize);
            default:
                return new StoryModeFactory(stepSize);
        }
    }

    private void initView() {
        view.setModeText(mode.name());
        view.setScoreText("P1: 0    P2: 0");
        view.setStatusText("Playing");
    }

    private void attachHandlers() {
        view.getPauseButton().setOnAction(e -> {
            if (currentState != null) {
                currentState.onPause();
            }
        });

        view.getResumeButton().setOnAction(e -> {
            if (currentState != null) {
                currentState.onResume();
            }
        });

        view.getResetButton().setOnAction(e -> {
            if (currentState != null) {
                currentState.onReset();
            }
        });

        view.getBackButton().setOnAction(e -> {
            stopGameLoop();
            appController.showPlayMenu();
        });
    }

    // 由 AppController 调用，把键盘事件注册到当前 Scene
    public void attachInputHandlers(Scene scene) {
        scene.setOnKeyPressed(e -> {
            KeyCode code = e.getCode();
            switch (code) {
                // === P1 (WASD) ===
                case W:
                    if (p1Strategy != null) p1Strategy.setCurrentDirection(Direction.UP);
                    break;
                case S:
                    if (p1Strategy != null) p1Strategy.setCurrentDirection(Direction.DOWN);
                    break;
                case A:
                    if (p1Strategy != null) p1Strategy.setCurrentDirection(Direction.LEFT);
                    break;
                case D:
                    if (p1Strategy != null) p1Strategy.setCurrentDirection(Direction.RIGHT);
                    break;

                // === P2 (方向键) - 自动检测是否可用 ===
                case UP:
                    if (p2Strategy != null) p2Strategy.setCurrentDirection(Direction.UP);
                    break;
                case DOWN:
                    if (p2Strategy != null) p2Strategy.setCurrentDirection(Direction.DOWN);
                    break;
                case LEFT:
                    if (p2Strategy != null) p2Strategy.setCurrentDirection(Direction.LEFT);
                    break;
                case RIGHT:
                    if (p2Strategy != null) p2Strategy.setCurrentDirection(Direction.RIGHT);
                    break;

                default:
                    break;
            }
        });
    }

    private void initGameLoop() {
        Canvas canvas = view.getGameCanvas();
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (!running) {
                    return;
                }

                if (lastFrameTime == 0L) {
                    lastFrameTime = now;
                    return;
                }

                double deltaSeconds = (now - lastFrameTime) / 1_000_000_000.0;
                lastFrameTime = now;

                updateModel(deltaSeconds);
                render(gc);
            }
        };
    }

    private void updateModel(double deltaSeconds) {
        if (tronMap == null) {
            return;
        }

        // 先推进一帧
        tronMap.updateFrame(deltaSeconds);

        // 更新分数显示
        if (player1 != null && player2 != null) {
            String scoreText = "P1: " + player1.getScore() + "    P2: " + player2.getScore();
            view.setScoreText(scoreText);
        }else if (player1 != null) {
            String scoreText = "P1: " + player1.getScore();
            view.setScoreText(scoreText);
        }

        // 如果这一帧结束后 game over，由当前状态来处理
        if (tronMap.isGameOver() && currentState != null) {
            currentState.onGameOver();
        }
    }

    private void render(GraphicsContext gc) {
        double width = gc.getCanvas().getWidth();
        double height = gc.getCanvas().getHeight();

        // 背景
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);

        // 网格
        gc.setStroke(Color.color(0.2, 0.2, 0.2));
        gc.setLineWidth(1);
        for (int x = 0; x <= width; x += 30) gc.strokeLine(x, 0, x, height);
        for (int y = 0; y <= height; y += 30) gc.strokeLine(0, y, width, y);

        if (tronMap == null) return;

        for (Player p : tronMap.getPlayers()) {
            gc.setFill(p.getId().equals("P1") ? Color.CYAN : Color.ORANGE);
            for (Position pos : p.getTrail()) {
                gc.fillRect(pos.getX(), pos.getY(), cellSize, cellSize);
            }
        }
    }

    /** 给 state 用：真正执行一次 GameOver 流程 */
    public void onGameOverInternal() {
        if (gameOverHandled) {
            return;
        }
        gameOverHandled = true;

        running = false;
        GameResult result = tronMap.getLastResult();
        if (result != null) {
            view.setStatusText(result.getMessage());
        } else {
            view.setStatusText("Game Over");
        }

        handleGameOver();
    }

    /** 只负责弹窗 + 录分 + 跳转高分榜 */
    private void handleGameOver() {
        if (player1 == null) {
            appController.showHighScores();
            return;
        }

        int finalScore = player1.getScore();

        javafx.application.Platform.runLater(() -> {
            TextInputDialog dialog = new TextInputDialog("Player1");
            dialog.setTitle("Game Over");
            dialog.setHeaderText("Game Over - " +
                    (tronMap.getLastResult() != null ? tronMap.getLastResult().getMessage() : ""));
            dialog.setContentText("Enter your name for the high score table:");

            dialog.showAndWait().ifPresent(name -> {
                String trimmed = name.trim();
                if (!trimmed.isEmpty()) {
                    highScoreService.addScore(trimmed, finalScore);
                }
                appController.showHighScores();
            });
        });
    }

    private void startGame() {
        running = true;
        lastFrameTime = 0L;
        if (gameLoop != null) {
            gameLoop.start();
        }
        view.setStatusText("Playing");
    }

    public void pauseGameInternal() {
        running = false;
        view.setStatusText("Paused");
    }

    public void resumeGameInternal() {
        if (!tronMap.isGameOver()) {
            running = true;
            lastFrameTime = 0L;
            view.setStatusText("Playing");
        }
    }

    public void resetGameInternal() {
        running = false;
        gameOverHandled = false;
        lastFrameTime = 0L;

        initSessionFromFactory();
        initView();

        running = true;
        view.setStatusText("Playing");
    }

    private void stopGameLoop() {
        running = false;
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }
}
