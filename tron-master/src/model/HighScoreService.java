package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Handles loading and saving of high scores.
 */
public class HighScoreService {

    private static final String FILE_PATH = "data/highscores.csv";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    /**
     * Load all high scores from a CSV file.
     */
    public List<HighScoreEntry> loadScores() {
        List<HighScoreEntry> result = new ArrayList<>();
        Path path = Paths.get(FILE_PATH);

        if (!Files.exists(path)) {
            // No file yet, return empty list
            return result;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 4) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    LocalDateTime time = LocalDateTime.parse(parts[2], FORMATTER);
                    String mode = parts[3];

                    result.add(new HighScoreEntry(name, score, time, mode));
                }
            }
        } catch (IOException | RuntimeException e) {
            // For coursework, printing stack trace is fine.
            e.printStackTrace();
        }

        // Sort descending by score
        result.sort(Comparator.comparingInt(HighScoreEntry::getScore).reversed());
        return result;
    }

    /**
     * Append a new high score to the file.
     */
    public void appendScore(HighScoreEntry entry) {
        Path path = Paths.get(FILE_PATH);

        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
        } catch (IOException ignored) {
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                path,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        )) {
            writer.write(entry.getPlayerName()
                    + "," + entry.getScore()
                    + "," + entry.getDateTime().format(FORMATTER)
                    + "," + entry.getMode());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
