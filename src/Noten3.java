import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class Noten3 {

    public static int getMode(Scanner input) {
        System.out.println("\n\nWas wollen Sie machen? ");
        System.out.println("0 - Beendet das Programm");
        System.out.println("1 - Note hinzufügen oder ändern");
        System.out.println("2 - Note zu einer Matrikelnummer suchen");
        System.out.println("3 - alle gespeicherten Einträge ausgeben");
        System.out.println("4 - Durchschnitt berechnen");
        return input.nextInt();
    }

    public static String get_id(Scanner input) {
        System.out.print("Wie lautet ihre Matrikelnummer? - ");
        input.nextLine();
        return input.nextLine();
    }

    public static double get_grade(Scanner input) {
        System.out.print("Wie lautet die Note? - ");
        return input.nextDouble();
    }

    public static void print_grades(HashMap<String, Double> hashmap) {
        for (Map.Entry<String, Double> entry : hashmap.entrySet()) {
            System.out.printf("%s hat die Note %f\n", entry.getKey(), entry.getValue());
        }
    }

    public static double calculate_average(HashMap<String, Double> hashmap) {
        double sum = 0.0;
        for (Map.Entry<String, Double> entry : hashmap.entrySet()) {
            sum += entry.getValue();
        }
        return sum / hashmap.size();
    }


    public static void main(String[] args) {
        HashMap<String, Double> grades = new HashMap<>();
        Scanner input = new Scanner(System.in);

        boolean isEnd = false;

        while(!isEnd) {
            int mode = getMode(input);

            if (mode == 0) {
                isEnd = true;
            } else if (mode == 1) {
                String id = get_id(input);
                double grade = get_grade(input);
                grades.put(id, grade);
            } else if (mode == 2) {
                String id = get_id(input);
                System.out.printf("Die Note von %s lautet: %f\n", id, grades.get(id));
            } else if (mode == 3) {
                print_grades(grades);
            } else if (mode == 4) {
                double average = calculate_average(grades);
                System.out.printf("Der Durchschnitt beträgt %f\n", average);
            }
        }
    }
}
