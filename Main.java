import java.util.ArrayList;
import java.util.Comparator;

public class Main {

    static class NameComparator implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return s1.name.compareToIgnoreCase(s2.name);
        }
    }

    static class RollNoComparator implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return s1.rollno - s2.rollno;
        }
    }

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(105, "David", "Denver"));
        students.add(new Student(101, "Alex", "Parker"));
        students.add(new Student(110, "Maria", "Aurora"));
        students.add(new Student(103, "Zach", "Littleton"));
        students.add(new Student(108, "Brian", "Lakewood"));
        students.add(new Student(102, "Emily", "Boulder"));
        students.add(new Student(107, "Chris", "Arvada"));
        students.add(new Student(104, "Sarah", "Thornton"));
        students.add(new Student(109, "James", "Castle Rock"));
        students.add(new Student(106, "Olivia", "Centennial"));

        System.out.println("Original List:");
        printStudents(students);

        SelectionSort.sort(students, new NameComparator());
        System.out.println("\nSorted by Name:");
        printStudents(students);

        SelectionSort.sort(students, new RollNoComparator());
        System.out.println("\nSorted by Roll Number:");
        printStudents(students);
    }

    public static void printStudents(ArrayList<Student> students) {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}