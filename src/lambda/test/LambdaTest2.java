package lambda.test;

import java.util.function.Predicate;

public class LambdaTest2 {
    public static void main(String[] args) {
        Predicate<String> toStringLength = s->s.length()>=5;
        System.out.println("hello의 길이는 5를 넘을까요? " + toStringLength.test("hello"));
    }
}
