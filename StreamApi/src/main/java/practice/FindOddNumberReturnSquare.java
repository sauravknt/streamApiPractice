package practice;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class FindOddNumberReturnSquare {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(1,2,3,44,55,6,4,3,2,9,0,2,1,35,76);
        List<Integer> result=num.stream()
                .filter(n->n%2!=0)
                .map(x->x*x)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
