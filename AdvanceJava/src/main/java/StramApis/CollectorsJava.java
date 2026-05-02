package StramApis;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsJava {
    public static void main(String[] args) {

        List<String> list= Arrays.asList(
                "Tejas",
                "Kunal",
                "Somanath"
        );
//        Q1 group the names by the word counts
        System.out.println(list.stream().collect(Collectors.groupingBy(String::length)));
//        Q2 only 5 alphabets are includes in word sort
        System.out.println(list.stream().filter(x-> x.length()<5).collect(Collectors.toList()));

//        Q3 counting how many words are same in the string
        String str = "I love Codding I love java";
        System.out.println(Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(x-> x,Collectors.counting())));


    }
}
