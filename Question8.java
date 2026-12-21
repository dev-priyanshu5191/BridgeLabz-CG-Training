import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            int area = width * height;

            System.out.printf("Zones Overlap: Yes | Overlap Area: %d sq.m%n", area);
        }
        else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}