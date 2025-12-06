package model.map;

import model.GameResult;
import model.Player;
import model.Position;

import java.util.Collections;
import java.util.List;

public class TronMapSurvival extends TronMap {

    // 用来记录地图上哪些格子已经被占用了（轨迹/墙）
    // false = 空，true = 有墙或轨迹
    private final boolean[][] visited;

    public TronMapSurvival(int width, int height, List<Player> players) {
        super(width, height, players);

        // 初始化网格
        this.visited = new boolean[width][height];

        // 标记玩家初始位置为"已占用"
        for (Player p : players) {
            Position pos = p.getPosition();
            if (isValidPosition(pos)) {
                visited[pos.getX()][pos.getY()] = true;
            }
        }
    }

    @Override
    protected void updatePlayerDirections() {
        for (Player player : players) {
            // 使用 Player 类中正确的方法 updateDirection
            player.updateDirection(this);
        }
    }

    @Override
    protected void movePlayers() {
        for (Player player : players) {
            if (player.isAlive()) {
                player.move();
            }
        }
    }

    @Override
    protected void handleCollisions() {
        for (Player player : players) {
            if (!player.isAlive()) continue;

            Position pos = player.getPosition();
            int x = pos.getX();
            int y = pos.getY();

            // 1. 撞墙检测
            if (x < 0 || x >= width || y < 0 || y >= height) {
                player.die(); // 使用 Player 类的 die() 方法
                continue;
            }

            // 2. 撞轨迹检测 (检查 visited 数组)
            if (visited[x][y]) {
                player.die(); // 使用 Player 类的 die() 方法
                continue;
            }

            // 没死，标记当前位置
            visited[x][y] = true;
        }
    }

    @Override
    protected void updateScores(double deltaSeconds) {
        for (Player player : players) {
            if (player.isAlive()) {
                // 使用 Player 类的 addScore() 方法
                player.addScore(1);
            }
        }
    }

    @Override
    protected void checkAndSetGameResult() {
        if (players.isEmpty()) return;

        Player p1 = players.get(0);

        // 如果玩家死了，游戏结束
        if (!p1.isAlive()) {
            // 构造符合你定义的 GameResult (tie, winners, message)
            boolean isTie = false;
            List<Player> winners = Collections.emptyList(); // 没有赢家
            String message = "Game Over! Final Score: " + p1.getScore();

            this.lastResult = new GameResult(isTie, winners, message);
        }
    }

    // 辅助方法
    private boolean isValidPosition(Position pos) {
        return pos.getX() >= 0 && pos.getX() < width &&
                pos.getY() >= 0 && pos.getY() < height;
    }
}