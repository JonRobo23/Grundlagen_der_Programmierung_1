import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TextAnalyse {

    public static HashMap<String, Integer> countWords(String input) {
        String[] parts = input.split(" ");
        HashMap<String, Integer> counter = new HashMap<>();

        for (String part : parts) {
            if (!counter.containsKey(part)) {
                counter.put(part, 1);
            } else {
                counter.put(part, counter.get(part) + 1);
            }
        }
        return counter;
    }

    public static int number_of_words(String input) {
        return input.split(" ").length;
    }

    public static String longest_word(HashMap<String, Integer> counter) {
        int num_character = 0;
        String longest_word = "";

        for (Map.Entry<String, Integer> entry : counter.entrySet()) {
            String word = entry.getKey();
            if (word.length() > num_character) {
                num_character = word.length();
                longest_word = word;
            }
        }
        return longest_word;
    }

    public static String shortest_word(HashMap<String, Integer> counter) {
        int num_character = 100000;
        String shortest_word = "";

        for (Map.Entry<String, Integer> entry : counter.entrySet()) {
            String word = entry.getKey();
            if (word.length() < num_character) {
                num_character = word.length();
                shortest_word = word;
            }
        }
        return shortest_word;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Wie lautet der String, den Sie einlesen möchten?");
        String input_string = input.nextLine().replaceAll("[,.:;!]", "");
        System.out.print("Wie lautet Ihr Vergleichswort? -");
        String special_word = input.next();


        HashMap<String, Integer> counter = countWords(input_string.toLowerCase());
        int number_of_words = number_of_words(input_string);
        int number_of_characters = input_string.length();
        String longest_word  = longest_word(counter);
        String shortest_word = shortest_word(counter);
        int number_of_specific_word = 0;
        if (counter.containsKey(special_word))
            number_of_specific_word = counter.get(special_word);
        int number_of_different_words = counter.size();

        System.out.println(counter);

        System.out.printf("Es gibt %d Wörter\n", number_of_words);
        System.out.printf("Es gibt %d Zeichen\n", number_of_characters);
        System.out.printf("Das längste Wort ist %s\n", longest_word);
        System.out.printf("Das kürzeste Wort ist %s\n", shortest_word);
        System.out.printf("Das Wort %s kommt %d Mal vor\n", special_word, number_of_specific_word);
        System.out.printf("Es gibt insgesamt %d unterschiedliche Wörter\n", number_of_different_words);
    }
}
