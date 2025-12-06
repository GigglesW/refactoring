package model;

import java.util.Collections;
import java.util.List;

public class GameResult {

    private final boolean tie;
    private final List<Player> winners;
    private final String message;

    public GameResult(boolean tie, List<Player> winners, String message) {
        this.tie = tie;
        this.winners = winners == null ? Collections.emptyList()
                : Collections.unmodifiableList(winners);
        this.message = message;
    }

    public boolean isTie() {
        return tie;
    }

    public List<Player> getWinners() {
        return winners;
    }

    public String getMessage() {
        return message;
    }
}
