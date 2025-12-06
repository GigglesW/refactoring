package model.map;

import model.GameResult;
import model.Player;
import model.Position;

import java.util.*;

public class TronMapTwoPlayer extends TronMap {

    private double timeAccumulator = 0.0;

    public TronMapTwoPlayer(int width, int height, List<Player> players) {
        super(width, height, players);
        if (players.size() != 2) {
            throw new IllegalArgumentException("TwoPlayer map requires exactly 2 players");
        }
    }

    @Override
    protected void updatePlayerDirections() {
        for (Player p : players) {
            p.updateDirection(this);
        }
    }

    @Override
    protected void movePlayers() {
        for (Player p : players) {
            if (p.isAlive()) {
                p.move();
            }
        }
    }

    @Override
    protected void handleCollisions() {
        // 简单版：只检查越界
        for (Player p : players) {
            if (!p.isAlive()) continue;
            Position pos = p.getPosition();
            int x = pos.getX();
            int y = pos.getY();

            if (x < 0 || x >= width || y < 0 || y >= height) {
                p.die();
            }
        }

        // 2) 头对头碰撞：两个玩家移动到同一个格子 → 都死亡
        Map<Position, List<Player>> occupants = new HashMap<>();
        for (Player p : players) {
            if (!p.isAlive()) continue;
            Position pos = p.getPosition();
            occupants.computeIfAbsent(pos, k -> new ArrayList<>()).add(p);
        }

        for (List<Player> atPos : occupants.values()) {
            if (atPos.size() > 1) {
                // 多个玩家占同一格，全部死亡（两人对撞）
                for (Player p : atPos) {
                    p.die();
                }
            }
        }

        // 3) 轨迹碰撞：撞到自己/对方的尾巴
        for (Player p : players) {
            if (!p.isAlive()) continue;
            Position head = p.getPosition();

            // 3.1 撞到自己的轨迹（不包含当前头部这一格）
            List<Position> ownTrail = p.getTrail();
            int lastIndex = ownTrail.size() - 1;
            for (int i = 0; i < lastIndex; i++) {
                if (head.equals(ownTrail.get(i))) {
                    p.die();
                    break;
                }
            }
            if (!p.isAlive()) continue;

            // 3.2 撞到对方轨迹的任意一格
            for (Player other : players) {
                if (other == p) continue;
                for (Position pos : other.getTrail()) {
                    if (head.equals(pos)) {
                        p.die();
                        break;
                    }
                }
                if (!p.isAlive()) break;
            }
        }
    }

    @Override
    protected void updateScores(double deltaSeconds) {
        timeAccumulator += deltaSeconds;

        double scoreInterval = 0.05;

        while (timeAccumulator >= scoreInterval) {
            for (Player p : players) {
                if (p.isAlive()) {
                    p.addScore(1);
                }
            }
            timeAccumulator -= scoreInterval;
        }
    }

    @Override
    protected void checkAndSetGameResult() {
        boolean p1Alive = players.get(0).isAlive();
        boolean p2Alive = players.get(1).isAlive();

        if (p1Alive && p2Alive) {
            return; // 游戏还没结束
        }

        if (!p1Alive && !p2Alive) {
            lastResult = new GameResult(true, Arrays.asList(players.get(0), players.get(1)),
                    "Both players crashed. It's a tie!");
        } else if (p1Alive) {
            lastResult = new GameResult(false, List.of(players.get(0)), "Player 1 wins!");
        } else {
            lastResult = new GameResult(false, List.of(players.get(1)), "Player 2 wins!");
        }
    }
}
