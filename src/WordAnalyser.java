import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class WordAnalyser {

    // not case-sensitive and ignoring special characters
    public static HashMap<String, Integer> convert_to_hashmap(String input) {
        HashMap<String, Integer> counter = new HashMap<>();

        String onlyCharacter = input.replaceAll("[,;:!]", "");
        String[] parts = onlyCharacter.split(" ");

        for (String part : parts) {
            String lowercase = part.toLowerCase(Locale.ROOT);
            if (!counter.containsKey(lowercase)) {
                counter.put(lowercase, 1);
            } else {
                counter.put(lowercase, counter.get(lowercase) + 1);
            }
        }
        return counter;
    }

    public static void print(HashMap<String, Integer> hashmap) {
        System.out.println();
        for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
            System.out.printf("%d mal - %s\n", entry.getValue(), entry.getKey());
        }

    }

    public static void mostString(HashMap<String,  Integer> hashmap) {
        String mostString = "";
        int number = 0;
        for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
            if (entry.getValue() > number) {
                mostString = entry.getKey();
                number = entry.getValue();
            }
        }
        System.out.printf("Diese Strings kommen mit %d am häufigsten existieren: ", number);
        for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
            if (entry.getValue() == number) {
                System.out.printf("%s, ", entry.getKey());
            }
        }
        System.out.println();
        // System.out.printf("Der String %s kommt mit %d Mal am häufigsten vor\n", mostString, number);
    }

    public static void printNoDuplicates(HashMap<String, Integer> hashmap) {
        System.out.print("Diese Strings gibt es nur einmal: ");
        for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
            if (entry.getValue() == 1)
                System.out.printf("%s, ", entry.getKey());
        }
        System.out.println();

    }

    public static void printNumber(HashMap<String, Integer> hashmap) {
        int number_of_words = hashmap.size();
        System.out.printf("Es gibt %d unterschiedliche Strings\n", number_of_words);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welchen String möchten Sie verarbeiten?");
        String text = input.nextLine();

        HashMap<String, Integer> counter = convert_to_hashmap(text);

        mostString(counter);
        printNoDuplicates(counter);
        printNumber(counter);
        print(counter);


    }
}
