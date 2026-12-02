package day01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    void main() {
        IDFileReader idFileReader = new IDFileReader();
        HashMap<Integer, Integer> ids = idFileReader.readIDs();

        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(ids.entrySet());
        entries.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        int result = 0;
        for (int i = 0; i < 3; i++) {
            Map.Entry<Integer, Integer> entry = entries.get(i);
            System.out.println(entry.getKey() + ": " + entry.getValue());

            if (i == 0) {
                result = entry.getKey();
            } else {
                result *= entry.getKey();
            }
        }
        System.out.println(result);

        for (int i = entries.size() - 1; i >= entries.size() - 3; i--) {
            Map.Entry<Integer, Integer> entry = entries.get(i);
            System.out.println(entry.getKey() + ": " + entry.getValue());

            if (i == entries.size() - 1) {
                result = entry.getKey();
            } else {
                result *= entry.getKey();
            }
        }
        System.out.println(result);


    }
}
