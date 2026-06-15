package app;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] array = new int[10];
        Random random = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }

        System.out.println("Початковий масив: " + Arrays.toString(array));

        ArrayUtils.mergeSort(array);
        System.out.println("Відсортований масив: " + Arrays.toString(array));

        int target = array[3];
        System.out.println("\nШукаємо число: " + target);

        int resultIndex = ArrayUtils.binarySearch(array, target);
        if (resultIndex != -1) {
            System.out.println("Елемент знайдено за індексом: " + resultIndex);
        } else {
            System.out.println("Елемент не знайдено.");
        }
    }
}