package practice;
import java.util.*;
public class SecondLargestElement {
    public static void main(String[] args) {
        List<Integer> num=Arrays.asList(5,5,5);
        Integer result=num.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(result);

    }
}
