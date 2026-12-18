import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int daysInMonth;

        if (month == 2) {
            if (year % 400 == 0 || 
                (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        } 
        else if (month == 4 || month == 6 || 
                 month == 9 || month == 11) {
            daysInMonth = 30;
        } 
        else {
            daysInMonth = 31;
        }

        if (day < daysInMonth) {
            day++;
        } 
        else {
            day = 1;

            if (month < 12) {
                month++;
            } 
            else {
                month = 1;
                year++;
            }
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);

        sc.close();
    }
}