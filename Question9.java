import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char season = sc.next().charAt(0);
        int temp = sc.nextInt();

        String seasonName;
        String mode;

        if (season == 'S') {
            seasonName = "Summer";

            if (temp > 28) {
                mode = "High Cool";
            }
            else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }
        }
        else if (season == 'W') {
            seasonName = "Winter";

            if (temp < 16) {
                mode = "High Heat";
            }
            else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }
        }
        else {
            System.out.println("Invalid Season");
            sc.close();
            return;
        }

        System.out.printf("Season: %s | Temp: %d C -> Mode: %s%n",
                seasonName, temp, mode);

        sc.close();
    }
}