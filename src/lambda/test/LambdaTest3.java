package lambda.test;
import java.util.*;
public class LambdaTest3 {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 4, 5};
        Arrays.sort(arr, Comparator.reverseOrder());
        System.out.println(Arrays.toString(arr));
    }
}
