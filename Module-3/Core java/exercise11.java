import java.util.Scanner;

public class exercise11 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int num = sc.nextInt();

        long f = 1;

        for(int i = 1; i <= num; i++) {
            f *= i;
        }

        System.out.println("Factorial of " + num + " = " + f);

    }
}
