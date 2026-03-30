import java.util.Map;

public class Test {
    public static void main(String[] args) {

        String[] arr = {"a", "b", "a", "c", "b", "a"};

        Map<String, Integer> result = Main.countElements(arr);

        System.out.println(result);
    }
}