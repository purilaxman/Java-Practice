package java_practice.streamProblems.stringsProblems;

import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseString {
//    Write a program to reverse a String using Streams
    public static void main(String[] args) {

        String str="Hello Java Developers";
        String reversString=str.chars().mapToObj(c->(char) c).collect(Collectors.collectingAndThen(
                Collectors.toList(),
                list-> {
                    Collections.reverse(list);
                    return list.stream().map(String::valueOf)
                            .collect(Collectors.joining());
                }
        ));
        System.out.println("Reversed String = "+reversString);//output= srepoleveD avaJ olleH

    }
}
