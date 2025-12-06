package controller.state;

import controller.GameSceneController;

public class GameOverState implements GameState {

    private final GameSceneController controller;

    public GameOverState(GameSceneController controller) {
        this.controller = controller;
    }

    @Override
    public void onPause() {
        // GameOver 状态下 Pause/Resume 没意义
    }

    @Override
    public void onResume() {
        // 无效操作，保持 GameOver
    }

    @Override
    public void onReset() {
        // GameOver → Reset：开新局回到 Playing
        controller.resetGameInternal();
        controller.setCurrentState(new PlayingState(controller));
    }

    @Override
    public void onGameOver() {
    }
}
