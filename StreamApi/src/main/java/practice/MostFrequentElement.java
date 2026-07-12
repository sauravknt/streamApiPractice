package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentElement {
    public static void main(String[] args) {


        List<String> list = Arrays.asList("banana", "apple", "apple", "banana", "banana", "mango", "mango");

        Map.Entry<String, Long> result = list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream().max(Map.Entry.comparingByValue())
                .orElse(null);
        System.out.println(result);
    }
}
