package CRUD.DB;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseConfig {

    private static final Map<String, String> config = new HashMap<>();

    static {
        try {
            Path path = Paths.get(".env");
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {

                // Lewati baris kosong dan komentar
                if (line.trim().isEmpty() || line.trim().startsWith("#")) {
                    continue;
                }

                String[] parts = line.split("=", 2);

                if (parts.length == 2) {
                    config.put(parts[0].trim(), parts[1].trim());
                }
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file .env: " + e.getMessage());
        }
    }

    public static String get(String key) {
        return config.get(key);
    }
}