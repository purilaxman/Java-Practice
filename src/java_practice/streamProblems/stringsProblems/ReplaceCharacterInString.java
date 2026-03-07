package java_practice.streamProblems.stringsProblems;

import java.util.Collections;
import java.util.stream.Collectors;

//Write a program to replace character 'a' using strems
public class ReplaceCharacterInString {
    public static void main(String[] args) {
        String str="Hello Java Developers";

        String result=str.chars().mapToObj(c->(char) c).collect(Collectors.collectingAndThen(
                Collectors.toList(),
                list-> list.stream().filter(s->s!='a').map(String::valueOf).collect(Collectors.joining())
        ));
        System.out.println("Output String without char a ="+result);//Hello Jv Developers
    }
}
