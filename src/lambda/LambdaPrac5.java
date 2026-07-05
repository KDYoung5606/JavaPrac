package lambda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LambdaPrac5 {

    static class Student{
        String name;
        int score;

        public Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public String toString() {
            return name + "( " + score + " )";
        }
    }


    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("새롬", 85));
        students.add(new Student("하영", 90));
        students.add(new Student("규리", 95));
        students.add(new Student("지원", 85));

        // 점수를 오름차순으로 정렬
        students.sort((s1,s2) -> s1.score - s2.score);
        System.out.println(students);

        // 점수를 내림차순으로 정렬
        students.sort(Comparator.comparing((Student s) -> s.score).reversed());
        System.out.println(students);

        // 다중 조건 : 점수 내림차순, 점수가 같으면 이름 오름차순
        students.sort(
                Comparator.comparing((Student s)->s.score).reversed().thenComparing(s -> s.name));
        System.out.println(students);
    }
}
