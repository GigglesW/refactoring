package controller.state;

import controller.GameSceneController;

public class PlayingState implements GameState {

    private final GameSceneController controller;

    public PlayingState(GameSceneController controller) {
        this.controller = controller;
    }

    @Override
    public void onPause() {
        // 当前是 Playing → 点击 Pause：进入暂停状态
        controller.pauseGameInternal();
        controller.setCurrentState(new PausedState(controller));
    }

    @Override
    public void onResume() {
        // 已在 Playing 状态，Resume 没有意义，可以忽略
    }

    @Override
    public void onReset() {
        // Playing 下 Reset：直接重开一局，保持 Playing 状态
        controller.resetGameInternal();
        // 状态仍然是 Playing，不切换
    }

    @Override
    public void onGameOver() {
        // 只有在 Playing 中才可能正常进入 GameOver
        controller.onGameOverInternal();
        controller.setCurrentState(new GameOverState(controller));
    }
}
