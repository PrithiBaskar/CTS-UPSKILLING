import java.util.ArrayList;
import java.util.Scanner;
public class exercise24 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 1; i <= n; i++) {
            System.out.print("Enter student name " + i + ": ");
            students.add(sc.nextLine());
        }

        System.out.println("\nStudent Names:");

        for(String name : students) {
            System.out.println(name);
        }

    }
}
