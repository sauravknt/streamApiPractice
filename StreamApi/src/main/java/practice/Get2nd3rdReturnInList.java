package practice;
import java.util.*;
import java.util.stream.Collectors;

public class Get2nd3rdReturnInList {
    public static void main(String[] args) {
        List<Integer> number=Arrays.asList(4,5,7,5,3,1,98,66,54,33,22,56,79,98);
        List<Integer> result=number.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(result);

    }
}
