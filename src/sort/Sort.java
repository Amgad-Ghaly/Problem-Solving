package sort;
import java.util.*;

public class  Sort {
    public static void   main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        List<Student> students = new ArrayList<Student>();

        for (int i = 0; i < n; i++) {

            int id = input.nextInt();
            String name = input.next();
            double gpa = input.nextDouble();

            students.add(new Student(id, name, gpa));

        }

        Comparator<Student> ByGPA = (a, b) ->
                Double.compare(b.getCGPA(), a.getCGPA());

        Comparator<Student> ByName = (a, b) ->
                a.getName().compareTo(b.getName());

        Comparator<Student> ById = (a, b) ->
                Integer.compare(a.getId(), b.getId());

        students.sort(ByGPA.thenComparing(ByName).thenComparing(ById));

        for (Student student : students) {
            System.out.println(student.getName());
        }














    }
}
