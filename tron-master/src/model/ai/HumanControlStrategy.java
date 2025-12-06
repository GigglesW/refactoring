package model.ai;

import model.Player;
import model.map.TronMap;
import util.Direction;

public class HumanControlStrategy implements ControlStrategy {

    // 由 GameSceneController 通过键盘事件更新
    private volatile Direction currentDirection;

    public HumanControlStrategy(Direction initialDirection) {
        this.currentDirection = initialDirection;
    }

    /**
     * 供 Controller 调用的方向更新接口。
     * 规则：
     * - null 输入直接忽略
     * - 如果新方向与当前方向相反（180° 掉头），忽略本次输入
     * - 其他情况正常更新方向
     */
    public void setCurrentDirection(Direction newDirection) {
        if (newDirection == null) {
            return;
        }

        Direction old = this.currentDirection;

        // 防止 180° 掉头：如果新方向和当前方向相反，则无视按键
        if (old != null && newDirection.isOpposite(old)) {
            return;
        }

        this.currentDirection = newDirection;
    }

    @Override
    public Direction nextDirection(Player player, TronMap map) {
        // 简单返回当前记录的方向
        return currentDirection;
    }
}
