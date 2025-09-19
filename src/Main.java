import algo.MergeSort;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] numbers = {42, 17, 8, 99, 23, 56, 4, 78, 12};

        System.out.println("Before sorting: " + Arrays.toString(numbers));

        MergeSort.sort(numbers);

        System.out.println("After sorting: " + Arrays.toString(numbers));
    }
}



