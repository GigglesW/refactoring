package model.modefactory;

import model.HumanPlayer;
import model.Player;
import model.Position;
import model.ai.HumanControlStrategy;
import model.map.TronMap;
import model.map.TronMapSurvival;
import model.map.TronMapTwoPlayer; // 先复用已有两人地图逻辑
import util.Direction;

import java.util.Collections;
import java.util.List;

public class SurvivalModeFactory implements GameModeFactory {

    private final int stepSize;

    public SurvivalModeFactory(int stepSize) {
        this.stepSize = stepSize;
    }

    @Override
    public GameSession createSession(int width, int height) {
        // 只创建一个人类玩家，例如从中间偏左开始
        HumanPlayer p1 = new HumanPlayer(
                "P1",
                new Position(width / 2, height / 2),
                Direction.RIGHT,
                stepSize
        );

        HumanControlStrategy p1Strategy = new HumanControlStrategy(Direction.RIGHT);
        p1.setControlStrategy(p1Strategy);

        List<Player> players = Collections.singletonList(p1);

        // 暂时复用 TronMapTwoPlayer，实际上是 1 人地图
        TronMap map = new TronMapSurvival(width, height, players);

        // 这里 player2 / strategy2 都是 null
        return new GameSession(map, players, p1, p1Strategy, null , null);
    }
}
