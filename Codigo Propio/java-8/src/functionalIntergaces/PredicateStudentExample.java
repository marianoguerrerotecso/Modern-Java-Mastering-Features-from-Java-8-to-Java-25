package functionalIntergaces;

import data.Student;
import data.StudentDataBase;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PredicateStudentExample {

    static Predicate<Student> p1 = (s) -> s.getGradeLevel() >= 3;
    static Predicate<Student> p2 = (s) -> s.getGpa() >= 3.9;

    public static void filterStudentByGradeLevelMarianoImplementation() {

        List<Student> students = StudentDataBase.getAllStudents();
        List<Student> studentsFiltered = new ArrayList<>();

        students.forEach((student -> {
            if (p1.test(student)) {
                studentsFiltered.add(student);
            }
        }));

        System.out.println("Student list : " + students);
        System.out.println("Filtered Student list : " + studentsFiltered);

    }

    public static void filterStudentByGpa() {

        List<Student> students = StudentDataBase.getAllStudents();
        List<Student> studentsFiltered = new ArrayList<>();

        students.forEach((student -> {
            if (p2.test(student)) {
                studentsFiltered.add(student);
            }
        }));

        System.out.println("Student list : " + students);
        System.out.println("Filtered Student list : " + studentsFiltered);

    }

    public static void filterStudents() {

        List<Student> students = StudentDataBase.getAllStudents();
        List<Student> studentsFiltered = new ArrayList<>();

        students.forEach((student -> {
            if (p1.and(p2).test(student)) {
                studentsFiltered.add(student);
            }
        }));

        System.out.println("Student list : " + students);
        System.out.println("Filtered Student list : " + studentsFiltered);

    }

    public static void filterStudentsNegate() {

        List<Student> students = StudentDataBase.getAllStudents();
        List<Student> studentsFiltered = new ArrayList<>();

        students.forEach((student -> {
            if (p1.or(p2).negate().test(student)) {
                studentsFiltered.add(student);
            }
        }));

        System.out.println("Student list : " + students);
        System.out.println("Filtered Student list : " + studentsFiltered);

    }

    public static void main(String[] args) {
        filterStudentByGradeLevelMarianoImplementation();
        System.out.println("----------------");
        filterStudentByGpa();
        System.out.println("-----------------");
        filterStudents();
        System.out.println("---------------");
        filterStudentsNegate();
    }
}
