package lambda;
import java.util.*;
import java.util.function.Predicate;

public class LambdaPrac2 {
    public static void main(String[] args) {
        // Predicate 예제
        // 짝수인지 판단하는 예제
        Predicate<Integer> isEven = x -> x%2 == 0;
        System.out.println("isEven.test(4) = " + isEven.test(4));
        System.out.println("isEven.test(3) = " + isEven.test(3));


        // 문자열 길이가 5인지 확인하는 람다식
        Predicate<String> isLongEnough = x -> x.length() >= 5;
        System.out.println("isLongEnough.test(hello) = " + isLongEnough.test("hello"));
        System.out.println("isLongEnough.test(test) = " + isLongEnough.test("test"));


        // negate : 조건을 반대로 뒤집기
        Predicate<Integer> isOdd = isEven.negate();
        System.out.println("isOdd.test(5) = " + isOdd.test(5));

        // and : 2가지 조건을 모두 만족해야함
        Predicate<Integer> isPositive = x -> x > 0;
        Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);
        System.out.println("isPositive.test(4) = " + isPositive.test(4));
        System.out.println("isPositiveAndEven.test(-4) = " + isPositiveAndEven.test(-4));
    }
}
