package day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    private final String COLORS = "roygbv";

    private int step(int from, int to) {
        int step = Math.floorMod(to - from, 6);
        return step == 0 ? 6 : step;
    }

    private long distance(String program) {
        int position = 0;
        long total = 0;

        for (char c : program.toCharArray()) {
            int target = COLORS.indexOf(c);

            if (target < 0 ) {
                continue;
            }

            total += step(position, target);
            position = target;
        }
        return total;
    }

    private long rearrangedDistance(String program) {
        long[] count = new long[6];
        long remaining = 0;
        for (char c : program.toCharArray()) {
            int index = COLORS.indexOf(c);
            if (index < 0) {
                continue;
            }
            count[index]++;
            remaining++;
        }

        int position = 0;
        int total = 0;

        while (remaining > 0) {
            for (int distance = 6; distance >= 1; distance--) {
                int target = (position + distance) % 6;
                if (count[target] > 0) {
                    count[target]--;
                    remaining--;
                    total += step(position, target);
                    position = target;
                    break;
                }
            }
        }
        return total;
    }

    void main() {
        try {
            String input = Files.readString(Path.of("src/main/resources/day02/input.txt"));
            System.out.println(distance(input));
            System.out.println(rearrangedDistance(input));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
