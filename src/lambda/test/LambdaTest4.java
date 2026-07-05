package lambda.test;
import java.util.*;
public class LambdaTest4 {
    static class Person{
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return name + "( " + age + " )";
        }


        public static void main(String[] args) {
            List<Person> persons = new ArrayList<>();
            persons.add(new Person("새롬", 30));
            persons.add(new Person("하영", 29));
            persons.add(new Person("규리", 29));
            persons.add(new Person("지선", 28));
            persons.add(new Person("지원", 28));
            persons.add(new Person("나경", 27));
            persons.add(new Person("채영", 27));
            persons.add(new Person("서연", 27));
            persons.add(new Person("지헌", 24));

            persons.sort(Comparator.comparing((Person p)->p.age).reversed().thenComparing(p->p.name));
            System.out.println(persons);
        }
    }
}
