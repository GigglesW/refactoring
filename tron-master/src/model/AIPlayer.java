package model;

import util.Direction;

public class AIPlayer extends Player {

    public AIPlayer(String id, Position startPosition, Direction startDirection, int stepSize) {
        // 修复：同样传 4 个参数
        super(id, startPosition, startDirection, stepSize);
    }

    // 同样，请删除这里的 computeNextPosition 方法
    // 因为新的 Player.java 里的 move() 方法已经能处理 AI 的移动和加速了
}