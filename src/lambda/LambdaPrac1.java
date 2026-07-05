package lambda;
import java.util.*;
import java.util.function.Function;

public class LambdaPrac1 {
    public static void main(String[] args) {
        // 정수를 받아서 제곱한 값을 리턴하는 람다식
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("square = " + square.apply(5));

        // 문자열을 받아서 길이를 리턴 ( 입력타입과 출력타입이 다를 수 있음)
        Function<String, Integer> length = x -> x.length();
        System.out.println("String length = " + length.apply("Hello"));

        // andthen : 함수를 연결해서 순차적으로 적용
        Function<Integer, Integer> addOne = x -> x + 1;
        Function<Integer, Integer> squareThenAddOne = square.andThen(addOne);
        System.out.println(squareThenAddOne.apply(3));
    }
}
