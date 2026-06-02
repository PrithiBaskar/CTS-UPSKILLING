import java.util.Scanner;

public class exercise15 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        StringBuilder reversed = new StringBuilder(str);
        reversed.reverse();

        System.out.println("Reversed String: " + reversed);

    }
}
