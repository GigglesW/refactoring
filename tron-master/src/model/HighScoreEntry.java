package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents one high score entry in the game.
 */
public class HighScoreEntry {

    private final String playerName;
    private final int score;
    private final LocalDateTime dateTime;
    private final String mode; // e.g. "Survival", "Two Player", "Story"

    private static final DateTimeFormatter DISPLAY_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public HighScoreEntry(String playerName, int score, LocalDateTime dateTime, String mode) {
        this.playerName = playerName;
        this.score = score;
        this.dateTime = dateTime;
        this.mode = mode;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getMode() {
        return mode;
    }

    // For TableView display
    public String getFormattedDateTime() {
        return dateTime.format(DISPLAY_FORMATTER);
    }
}
