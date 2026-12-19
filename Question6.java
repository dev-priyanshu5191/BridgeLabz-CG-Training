import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Discriminant: " + 
                String.format("%.2f", d) + " | Nature: Two Real Roots");

            System.out.println("Root 1: " + 
                String.format("%.2f", root1) + " | Root 2: " + 
                String.format("%.2f", root2));
        }
        else if (d == 0) {
            double root = -b / (2 * a);

            System.out.println("Discriminant: " + 
                String.format("%.2f", d) + " | Nature: One Repeated Real Root");

            System.out.println("Root: " + String.format("%.2f", root));
        }
        else {
            System.out.println("Discriminant: " + 
                String.format("%.2f", d) + " | Nature: Complex (No Real Roots)");
        }

        sc.close();
    }
}