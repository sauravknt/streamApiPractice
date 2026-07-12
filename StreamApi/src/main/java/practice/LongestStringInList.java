package practice;
import java.util.*;
//You have list of Strings.Find the longest string in the list
public class LongestStringInList {
    public static void main(String[] args) {
        List<String> list=Arrays.asList("Bengaluru","Delhi","Hyderabad","Patna");
        Optional<String> result=list.stream()
                .max(Comparator.comparing(st->st.length()));
        if(result.isPresent())
        {
            System.out.println(result.get());
        }
        System.out.println(result);
    }
}
