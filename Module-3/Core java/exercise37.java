public class exercise37 {

    public static int addNumbers(int a, int b) {
        return a + b;
    }

    public static String greet(String name) {
        return "Hello, " + name + "!";
    }

    public static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int sum = addNumbers(x, y);
        System.out.println("Sum: " + sum);
        System.out.println(greet("Community Portal"));
        System.out.println("5! = " + factorial(5));

        System.out.println("\nTo inspect bytecode, run:");
        System.out.println("  javac BytecodeDemo.java");
        System.out.println("  javap -c BytecodeDemo");
    }
}
