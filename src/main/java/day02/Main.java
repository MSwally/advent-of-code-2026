package day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    private final String COLORS = "roygbv";

    private long distance(String program) {
        int position = 0;
        long total = 0;

        for (char c : program.toCharArray()) {
            int target = COLORS.indexOf(c);

            if (target < 0 ) {
                continue;
            }

            int steps = Math.floorMod(target - position, 6);
            if (steps == 0) {
                steps = 6;
            }

            total += steps;
            position = target;
        }
        return total;
    }

    void main() {
        try {
            String input = Files.readString(Path.of("src/main/resources/day02/input.txt"));
            System.out.println(distance(input));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
