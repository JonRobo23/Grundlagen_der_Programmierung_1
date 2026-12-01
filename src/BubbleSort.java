

public class BubbleSort {

    public static int[] sort(int[] list) {

        boolean isSorted = false;
        int counter = 0;
        while (!isSorted) {
            isSorted = true;
            for (int i = 0; i < list.length - 1; i++) {
                if (list[i] > list[i+1]) {
                    int number = list[i];
                    list[i] = list[i+1];
                    list[i+1] = number;
                    isSorted = false;
                }
                counter++;
            }
        }
        System.out.println(counter);
        return list;
    }

    public static void main(String[] args) {
        int[] list = {1, 10, 8, 4, 3, 0};

        int[] sorted_list = sort(list);

        for (int item : sorted_list) {
            System.out.printf("%d, ", item);
        }

    }
}
