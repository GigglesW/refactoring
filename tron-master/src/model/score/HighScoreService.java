package model.score;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class HighScoreService {

    private final HighScoreRepository repository;

    public HighScoreService() {
        this.repository = new HighScoreRepository();
    }

    public HighScoreService(HighScoreRepository repository) {
        this.repository = repository;
    }

    public List<HighScoreEntry> getTopScores(int limit) {
        List<HighScoreEntry> all = repository.loadAll();
        Collections.sort(all); // 使用 HighScoreEntry.compareTo 按分数排序
        if (limit <= 0 || all.size() <= limit) {
            return all;
        }
        return all.subList(0, limit);
    }

    public void addScore(String playerName, int score) {
        HighScoreEntry entry = new HighScoreEntry(playerName, score, LocalDateTime.now());
        repository.append(entry);
    }

    // 以后你可以加按模式区分、清空排行榜等方法
}
