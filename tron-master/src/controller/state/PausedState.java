package controller.state;

import controller.GameSceneController;

public class PausedState implements GameState {

    private final GameSceneController controller;

    public PausedState(GameSceneController controller) {
        this.controller = controller;
    }

    @Override
    public void onPause() {
        // 已经是 Paused，再点 Pause 不做事
    }

    @Override
    public void onResume() {
        // 暂停 → 恢复
        controller.resumeGameInternal();
        controller.setCurrentState(new PlayingState(controller));
    }

    @Override
    public void onReset() {
        // 暂停 → 重置：重新开局，回到 Playing
        controller.resetGameInternal();
        controller.setCurrentState(new PlayingState(controller));
    }

    @Override
    public void onGameOver() {
        // 理论上 Paused 下不会发生 game over（updateModel 不再推进），可以忽略
    }
}
