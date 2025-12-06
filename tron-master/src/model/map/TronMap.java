package model.map;

import model.GameResult;
import model.Player;

import java.util.Collections;
import java.util.List;

public abstract class TronMap {

    protected final int width;
    protected final int height;
    protected final List<Player> players;

    protected GameResult lastResult;

    public TronMap(int width, int height, List<Player> players) {
        this.width = width;
        this.height = height;
        this.players = players;
    }

    /**
     * 模板方法：一帧中游戏更新的完整流程。
     */
    public final void updateFrame(double deltaSeconds) {
        if (isGameOver()) return;

        // === 新增：更新加速计时器 ===
        for (Player p : players) {
            if (p instanceof model.Player) { // 确保是我们的 Player 类
                p.updateBoostState(deltaSeconds);
            }
        }

        updatePlayerDirections();
        movePlayers();
        handleCollisions();
        updateScores(deltaSeconds);
        checkAndSetGameResult();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isGameOver() {
        return lastResult != null;
    }

    public GameResult getLastResult() {
        return lastResult;
    }

    // ===== 以下为子类需要实现的抽象步骤 =====

    /**
     * 让每个玩家根据控制策略更新方向。
     */
    protected abstract void updatePlayerDirections();

    /**
     * 移动玩家（通常就是调用 player.move()）。
     */
    protected abstract void movePlayers();

    /**
     * 处理所有碰撞（墙、轨迹、玩家之间）并设置玩家存活状态。
     */
    protected abstract void handleCollisions();

    /**
     * 根据当前状态更新分数（例如生存时间、击败对手等）。
     */
    protected abstract void updateScores(double deltaSeconds);

    /**
     * 检查是否游戏结束，如结束则设置 lastResult。
     */
    protected abstract void checkAndSetGameResult();
}
