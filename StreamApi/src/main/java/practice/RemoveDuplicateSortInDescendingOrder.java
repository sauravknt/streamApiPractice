package practice;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicateSortInDescendingOrder {
    public static void main(String[] args) {

        List<Integer> number = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 8, 9, 9, 1, 1, 1, 1);
        List<Integer> result = number.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(result);
    }


}
