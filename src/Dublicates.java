import java.util.HashMap;
import java.util.Scanner;

public class Dublicates {
    public static boolean containsDuplicate(int[] values) {
        for (int i = 0; i < values.length; i++) {
            for (int x = 1 + i; x < values.length; x++) {
                if (values[x] == values[i])
                    return true;
            }
        }
        return false;
    }
    public static boolean fastDuplicate(int[] values) {
        HashMap<Integer, Boolean> hashmap = new HashMap<>();
        for (int value : values) {
            if (hashmap.containsKey(value)) {
                return true;
            } else {
                hashmap.put(value, true);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] list = { 0, 1, 2, 4, 5, 10 };

        Scanner input = new Scanner(System.in);
        String[] numbers = input.nextLine().split(" ");


        if (fastDuplicate(list)) {
            System.out.println("Diese Liste beinhaltet Duplikate");
        } else {
            System.out.println("Diese Liste beinhaltet keine Duplikate");
        }
    }
}
