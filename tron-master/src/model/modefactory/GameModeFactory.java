package model.modefactory;

public interface GameModeFactory {

    /**
     * 创建一个完整的游戏会话，包括:
     *  - 地图 (TronMap)
     *  - 所有玩家列表
     *  - 主人类玩家及其 ControlStrategy
     *
     * @param width  地图宽度（像素）
     * @param height 地图高度（像素）
     */
    GameSession createSession(int width, int height);
}
