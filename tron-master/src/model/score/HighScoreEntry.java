package model.score;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class HighScoreEntry implements Comparable<HighScoreEntry> {

    private final String playerName;
    private final int score;
    private final LocalDateTime createdAt;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public HighScoreEntry(String playerName, int score, LocalDateTime createdAt) {
        this.playerName = playerName;
        this.score = score;
        this.createdAt = createdAt;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // 用于写回文件的一行格式：name,score,ISO_TIME
    public String toFileLine() {
        return playerName + "," + score + "," + createdAt.format(FORMATTER);
    }

    // 从一行解析，高容错一点：支持 "name,score,datetime" 或 "name score"
    public static HighScoreEntry fromFileLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
        String trimmed = line.trim();
        try {
            if (trimmed.contains(",")) {
                String[] parts = trimmed.split(",");
                if (parts.length >= 2) {
                    String name = parts[0].trim();
                    int score = Integer.parseInt(parts[1].trim());
                    LocalDateTime time = parts.length >= 3 && !parts[2].trim().isEmpty()
                            ? LocalDateTime.parse(parts[2].trim(), FORMATTER)
                            : LocalDateTime.now();
                    return new HighScoreEntry(name, score, time);
                }
            } else {
                // 兼容 "name score" 格式
                String[] parts = trimmed.split("\\s+");
                if (parts.length >= 2) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    return new HighScoreEntry(name, score, LocalDateTime.now());
                }
            }
        } catch (Exception ignored) {
            // 解析失败就丢弃这一行
        }
        return null;
    }

    @Override
    public int compareTo(HighScoreEntry other) {
        // 分数从高到低排序
        return Integer.compare(other.score, this.score);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HighScoreEntry)) return false;
        HighScoreEntry that = (HighScoreEntry) o;
        return score == that.score &&
                Objects.equals(playerName, that.playerName) &&
                Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerName, score, createdAt);
    }
}
