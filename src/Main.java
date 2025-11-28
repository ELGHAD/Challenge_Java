import java.util.HashMap;
import java.util.Map;

public class Main {

    public static Map<Integer, Integer> countFrequency(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        return freq;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 2};

        Map<Integer, Integer> result = countFrequency(arr);

        for (Map.Entry<Integer, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " apparaît " + entry.getValue() + " fois");
        }
    }
}
