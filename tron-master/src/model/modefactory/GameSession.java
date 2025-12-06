package model.modefactory;

import model.HumanPlayer;
import model.Player;
import model.ai.HumanControlStrategy;
import model.map.TronMap;

import java.util.List;

public class GameSession {

    private final TronMap map;
    private final List<Player> players;

    // === 统一命名 ===
    private final HumanPlayer player1;
    private final HumanControlStrategy strategy1;

    private final Player player2;
    // 如果 P2 是 AI，这个策略就是 null；如果是人，就有值。
    private final HumanControlStrategy strategy2;

    public GameSession(TronMap map,
                       List<Player> players,
                       HumanPlayer player1,
                       HumanControlStrategy strategy1,
                       Player player2,
                       HumanControlStrategy strategy2) {
        this.map = map;
        this.players = players;
        this.player1 = player1;
        this.strategy1 = strategy1;
        this.player2 = player2;
        this.strategy2 = strategy2;
    }

    public TronMap getMap() {
        return map;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public HumanPlayer getPlayer1() {
        return player1;
    }

    public HumanControlStrategy getStrategy1() {
        return strategy1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public HumanControlStrategy getStrategy2() {
        return strategy2;
    }
}