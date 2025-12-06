package controller.state;

public interface GameState {

    /** 用户点击 Pause 时的行为 */
    void onPause();

    /** 用户点击 Resume 时的行为 */
    void onResume();

    /** 用户点击 Reset 时的行为 */
    void onReset();

    /** 检测到游戏结束时的行为 */
    void onGameOver();
}
