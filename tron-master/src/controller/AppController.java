package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;
import util.GameMode;
import view.HighScoreSceneView;
import view.MainMenuView;
import view.PlayMenuView;
import javafx.scene.Scene;
import view.GameSceneView;
import controller.GameSceneController;


public class AppController {

    private final Stage primaryStage;

    public AppController(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Tron Master FX");
    }

    // ===== 显示主菜单 =====
    public void showMainMenu() {
        MainMenuView view = new MainMenuView();
        new MainMenuController(this, view);

        Scene scene = new Scene(view, 800, 600);
        attachGlobalHandlers(scene);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ===== 显示模式选择菜单 =====
    public void showPlayMenu() {
        PlayMenuView view = new PlayMenuView();
        new PlayMenuController(this, view);

        Scene scene = new Scene(view, 800, 600);
        attachGlobalHandlers(scene);

        primaryStage.setScene(scene);
    }

    // ===== 启动游戏场景 =====
    public void startGame(GameMode mode) {
        view.GameSceneView view = new view.GameSceneView();
        GameSceneController controller = new GameSceneController(this, view, mode);

        Scene scene = new Scene(view, 800, 700);
        controller.attachInputHandlers(scene);   // 把键盘事件交给 GameSceneController
        attachGlobalHandlers(scene);             // 以后有全局快捷键可以继续用

        primaryStage.setScene(scene);
        primaryStage.show();

        view.requestFocus(); // 确保可以收到键盘事件
    }



// 顶部记得加这两个 import（IDE 通常会自动提示）

    // ===== 显示高分榜 =====
    public void showHighScores() {
        HighScoreSceneView view = new HighScoreSceneView();
        new HighScoreSceneController(this, view);

        Scene scene = new Scene(view, 600, 500);
        attachGlobalHandlers(scene);

        primaryStage.setScene(scene);
        primaryStage.show();
    }


    // ===== 显示说明页（后面实现）=====
    public void showInfo() {
        // TODO: InfoSceneView + InfoSceneController
    }

    // ===== 显示设置页（可选）=====
    public void showOptions() {
        // TODO: OptionSceneView + OptionSceneController
    }

    private void attachGlobalHandlers(Scene scene) {
        // 之后可以在这里注册全局按键，比如 ESC 暂停、返回等
    }
}
