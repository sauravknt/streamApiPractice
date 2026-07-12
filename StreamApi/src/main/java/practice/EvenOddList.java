package practice;
//you have a list of Integers. Divide numbers into even and odd
import java.util.*;
import java.util.stream.Collectors;

public class EvenOddList {
    public static void main(String[] args) {
        List<Integer> number=Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);

        Map<Boolean, List<Integer>> collect = number.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(collect);

    }
}
