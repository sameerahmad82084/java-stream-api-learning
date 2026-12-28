package IntermediateMethode.ToMapMethode;

import java.lang.reflect.Array;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[]args){
        List<Integer>number= List.of(276, 312, 498, 589, 698, 7345);
        //Convert each number into a key and its square into a value.
        System.out.println("Convert each number into a key and its square into a value.");
        number.stream().collect(Collectors.toMap(ele->ele,
                ele->ele*ele)).forEach((key,value)->
                System.out.println("square of "+key+":"+value));

        //Create a map where the key is the number and the value is the sum of its digits.how to solve this
        System.out.println("Create a map where the key is the number and the value is the sum of its digits.how to solve this");
        number.stream().collect(Collectors.toMap(ele->ele,
                ele->{
                     int sum=0;
                     int n=ele;
                     while(n>=10){
                        int rem=n%10;
                        sum+=rem;
                        n=n/10;
                  }
                     sum+=n;
                     return sum;
                })).forEach((key,value)-> System.out.println("sum of digit "+key+":"+value));

    }
}
