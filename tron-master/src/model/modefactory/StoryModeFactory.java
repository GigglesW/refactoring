package model.modefactory;

import model.AIPlayer;
import model.HumanPlayer;
import model.Player;
import model.Position;
import model.ai.HumanControlStrategy;
import model.ai.RandomAIStrategy; // 确保你有这个AI策略
import model.map.TronMap;
import model.map.TronMapTwoPlayer;
import util.Direction;

import java.util.Arrays;
import java.util.List;

public class StoryModeFactory implements GameModeFactory {

    private final int stepSize;

    public StoryModeFactory(int stepSize) {
        this.stepSize = stepSize;
    }

    @Override
    public GameSession createSession(int width, int height) {
        // P1: 人类
        HumanPlayer p1 = new HumanPlayer("P1", new Position(width / 4, height / 2), Direction.RIGHT, stepSize);
        HumanControlStrategy s1 = new HumanControlStrategy(Direction.RIGHT);
        p1.setControlStrategy(s1);

        // P2: 电脑 AI
        AIPlayer p2 = new AIPlayer("P2 (AI)", new Position(3 * width / 4, height / 2), Direction.LEFT, stepSize);
        // 给 AI 绑定自动寻路/随机策略
        p2.setControlStrategy(new RandomAIStrategy());

        List<Player> players = Arrays.asList(p1, p2);
        TronMap map = new TronMapTwoPlayer(width, height, players);

        // 重点：最后一个参数传 null，表示 P2 不需要键盘控制
        return new GameSession(map, players, p1, s1, p2, null);
    }
}