package day01;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;

public class IDFileReader {
    public HashMap<Integer, Integer> readIDs() {
        HashMap<Integer, Integer> ids = new HashMap<>();
        Path path = Paths.get("src/main/resources/day01/input.txt");
        if (Files.exists(path)) {
            try (BufferedReader reader = Files.newBufferedReader(path)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    int id = Integer.parseInt(line);

                    ids.merge(id, 1, Integer::sum);
                    // same as:
                    // ids.merge(id, 1, (a, b) -> Integer.sum(a, b));
                    // ids.merge(id, 1, (a, b) -> a + b);
                }
            } catch (IOException e) {
                System.err.println(e.getMessage());;
            }
        }
        return ids;
    }
}
