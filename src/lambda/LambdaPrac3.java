package lambda;
import java.util.*;
import java.util.function.Consumer;

public class LambdaPrac3 {
    public static void main(String[] args) {
        // 값을 받아서 출력만 함
        Consumer<String> printer = s -> System.out.println("입력값 : " + s);
        printer.accept("hello");

        // List.forEach는 Consumer를 매개변수로 받는 대표적인 예
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        numbers.forEach(n -> System.out.println(n + "의 제곱은 " + (n*n)));

        // andThen : 여러 동작을 순차적으로 실행
        Consumer<String> upperString = s -> System.out.println(s.toUpperCase());
        Consumer<String> combined = printer.andThen(upperString);
        combined.accept("java");
     }
}
