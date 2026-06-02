public class exercise38 {
    private String name;
    private int    score;

    public exercise38(String name, int score) {
        this.name  = name;
        this.score = score;
    }

    public void display() {
        System.out.println("Student: " + name + " | Score: " + score);
    }

    public String getGrade() {
        if      (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else                  return "F";
    }

    public static void main(String[] args) {
        exercise38 s1 = new exercise38("Alice", 95);
        exercise38 s2 = new exercise38("Bob",   78);

        s1.display();
        System.out.println("Grade: " + s1.getGrade());
        s2.display();
        System.out.println("Grade: " + s2.getGrade());

        System.out.println("\nCompile and decompile this file:");
        System.out.println("  javac DecompileDemo.java");
        System.out.println("  java -jar cfr.jar DecompileDemo.class");
    }
}
