
import java.util.Scanner;

public class Question7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char roomType = sc.next().charAt(0);
        int nights = sc.nextInt();
        String isPeak = sc.next();
        String isWeekend = sc.next();
        String isBreakfast = sc.next();
        double baseRate = 0;

        if(roomType == 'S'){
            baseRate = 2500;
        }
        else if(roomType == 'D'){
            baseRate = 4000;
        }
        else if(roomType == 'U'){
            baseRate = 7000;
        }
        else{
            System.out.println("Not Specified Room");
            sc.close();
            return;
        }

        if(isPeak.equalsIgnoreCase("Yes")){
            baseRate += (0.25*baseRate);
        }
        if(isWeekend.equalsIgnoreCase("Yes")){
            baseRate += 500;
        }
        if(isBreakfast.equalsIgnoreCase("Yes")){
            baseRate += 350;
        }
        System.out.println("Total Bill is: Rs %.2f%n"+ nights*baseRate);
    }
}