package lambda.test;

import java.util.function.Function;

public class LambdaTest1 {
    public static void main(String[] args) {
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("square.apply(4) = " + square.apply(4));
    }
}
