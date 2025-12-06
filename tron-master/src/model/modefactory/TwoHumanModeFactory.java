package model.modefactory;

import model.HumanPlayer;
import model.Player;
import model.Position;
import model.ai.HumanControlStrategy;
import model.map.TronMap;
import model.map.TronMapTwoPlayer;
import util.Direction;

import java.util.Arrays;
import java.util.List;

public class TwoHumanModeFactory implements GameModeFactory {

    private final int stepSize;

    public TwoHumanModeFactory(int stepSize) {
        this.stepSize = stepSize;
    }

    @Override
    public GameSession createSession(int width, int height) {
        // P1: 人类 (WASD)
        HumanPlayer p1 = new HumanPlayer("P1", new Position(width / 4, height / 2), Direction.RIGHT, stepSize);
        HumanControlStrategy s1 = new HumanControlStrategy(Direction.RIGHT);
        p1.setControlStrategy(s1);

        // P2: 人类 (方向键)
        HumanPlayer p2 = new HumanPlayer("P2", new Position(3 * width / 4, height / 2), Direction.LEFT, stepSize);
        HumanControlStrategy s2 = new HumanControlStrategy(Direction.LEFT);
        p2.setControlStrategy(s2);

        List<Player> players = Arrays.asList(p1, p2);
        TronMap map = new TronMapTwoPlayer(width, height, players);

        // 两个策略都传进去
        return new GameSession(map, players, p1, s1, p2, s2);
    }
}