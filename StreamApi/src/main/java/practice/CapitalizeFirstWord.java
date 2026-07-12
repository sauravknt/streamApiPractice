package practice;
//Capitalize the first letter of each word
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CapitalizeFirstWord {
    public static void main(String[] args) {
        String input="hello world from java";

        String output=Stream.of(input.split(" "))
                .map(w->w.substring(0,1).toUpperCase()+w.substring(1))
                        .collect(Collectors.joining(" "));
        System.out.println(input);
        System.out.println(output);

    }
}
