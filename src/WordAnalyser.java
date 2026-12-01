import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WordAnalyser {

    public static void print(HashMap<String, Integer> hashmap) {
        System.out.println();
        for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
            System.out.printf("%d mal - %s\n", entry.getValue(), entry.getKey());
        }

    }

    public static void main(String[] args) {
        String text = "Java, Java und JAVA!";

        HashMap<String, Integer> counter = new HashMap<>();

        String onlyCharacter = text.replaceAll("[,;:!]", "");

        String[] parts = onlyCharacter.split(" ");

        for (String part : parts) {
            String lowercase = part.toLowerCase(Locale.ROOT);
            if (!counter.containsKey(lowercase)) {
                counter.put(lowercase, 1);
            } else {
                counter.put(lowercase, counter.get(lowercase) + 1);
            }
        }
        print(counter);

        for (int i = 0; i < parts.length; i++) {
            System.out.println(parts[i]);
        }
    }
}
