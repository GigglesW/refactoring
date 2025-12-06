package model.ai;

import model.Player;
import model.map.TronMap;
import util.Direction;

public interface ControlStrategy {

    /**
     * 根据当前玩家和地图状态，返回下一步方向。
     * @param player 当前玩家
     * @param map 当前地图
     * @return 下一个方向（可以返回 null 表示保持不变）
     */
    Direction nextDirection(Player player, TronMap map);
}
