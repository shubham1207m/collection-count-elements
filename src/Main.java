import java.util.HashMap;
import java.util.Map;

public class Main {

    public static <T> Map<T, Integer> countElements(T[] input) {

        Map<T, Integer> map = new HashMap<>();

        for (T element : input) {
            map.put(element, map.getOrDefault(element, 0) + 1);
        }

        return map;
    }
}