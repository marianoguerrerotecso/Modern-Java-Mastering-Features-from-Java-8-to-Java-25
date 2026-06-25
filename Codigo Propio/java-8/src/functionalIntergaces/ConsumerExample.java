package functionalIntergaces;

import data.Student;
import data.StudentDataBase;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {
    static Consumer<Student> c2 = (s) -> System.out.println(s.toString());
    static Consumer<Student> c3 = (s) -> System.out.println(s.getName());
    static Consumer<Student> c4 = (s) -> System.out.println(s.getActivities());

    public static void printName() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(c2);
    }

    public static void printNameAndActivitiesMarianoImplementation() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        Consumer<Student> c3 = (s) -> System.out.println(s.getName() + " " + s.getActivities().toString());
        studentList.forEach(c3);
    }

    public static void printNameAndActivities() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(c3.andThen(c4));
    }

    public static void printNameAndActivitiesUsingCondition() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach((student -> {
            if (student.getGradeLevel() >= 3 && student.getGpa() >= 3.9) {
                c3.andThen(c4).accept(student);
            }
        }));
    }

    public static void main(String[] args) {
        Consumer<String> c1 = (s) -> System.out.println(s.toUpperCase());

        c1.accept("java8");
        printName();
        System.out.println("-----------------------");
        printNameAndActivitiesMarianoImplementation();
        System.out.println("-----------------------");
        printNameAndActivities();
        System.out.println("-----------------------");
        printNameAndActivitiesUsingCondition();
    }
}
