package lambda.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.*;
public class LambdaTest5 {

    public static <T> T findMax(T[] array, Comparator<T> comparator){
        T max = array[0];
        for (T t : array) {
            if (comparator.compare(max, t) < 0) {
                max = t;
            }
        }
        return max;
    };

    public static void main(String[] args) {

         Integer[] intArr = {1,2,3,4,5};
         Double[] doubleArr = {1.0,2.0,3.0,4.0,5.0};

        System.out.println("IntegerArr Max Value = " + findMax(intArr, Comparator.naturalOrder()));
        System.out.println("DoubleArr Max Value = " + findMax(doubleArr, Comparator.naturalOrder()));

    }


}
