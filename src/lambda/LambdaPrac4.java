package lambda;

import java.util.function.Supplier;

public class LambdaPrac4 {
    public static void main(String[] args) {
        // 매개변수 없이 랜덤 숫자를 생성해서 리턴
        Supplier<Double> randomDouble = () -> Math.random();
        System.out.println(randomDouble.get());
        System.out.println(randomDouble.get());

        // 매개변수 없이 고정된 값을 리턴 (지연 실행이 핵심)
        Supplier<String> greeting = ()->"안녕하세요";
        System.out.println(greeting.get());

        // Supplier는 필요할 때만 값을 생성한다는 것이 핵심이다.
        // 예 : 무거운 객체 생성을 미뤄두고 get()이 호출될 때만 실제로 생성한다.

        Supplier<int[]> heavyArraySurplier = () -> {
            System.out.println("실제로 배열을 생성하는 중...");
            return new int[]{1,2,3};
        };

        System.out.println("아직 배열이 생성되지 않음");
        int[] n = heavyArraySurplier.get();
        System.out.println("생성된 배열의 길이 " + n.length);
    }
}
