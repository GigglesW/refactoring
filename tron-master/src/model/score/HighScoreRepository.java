package model.score;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class HighScoreRepository {

    // 统一只用这一份文件
    private static final String DEFAULT_PATH = "tron-master/src/assets/data/HighScores.txt";

    private final Path filePath;

    public HighScoreRepository() {
        this(DEFAULT_PATH);
    }

    public HighScoreRepository(String path) {
        this.filePath = Paths.get(path);
        System.out.println("[HighScoreRepository] Using file: " + filePath.toAbsolutePath());
    }

    public List<HighScoreEntry> loadAll() {
        List<HighScoreEntry> result = new ArrayList<>();

        if (!Files.exists(filePath)) {
            System.out.println("[HighScoreRepository] File not found, returning empty list");
            return result;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                HighScoreEntry entry = HighScoreEntry.fromFileLine(line);
                if (entry != null) {
                    result.add(entry);
                } else {
                    System.out.println("[HighScoreRepository] Skip unparsable line " + lineNum + ": " + line);
                }
            }
            System.out.println("[HighScoreRepository] Loaded " + result.size() + " entries");
        } catch (IOException e) {
            e.printStackTrace();
        }

        return result;
    }

    public void append(HighScoreEntry entry) {
        try {
            Files.createDirectories(filePath.getParent());

            try (BufferedWriter writer = Files.newBufferedWriter(
                    filePath,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            )) {
                writer.write(entry.toFileLine());
                writer.newLine();
                writer.flush();
            }
            System.out.println("[HighScoreRepository] Appended entry: " + entry.toFileLine());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
