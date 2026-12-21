import java.util.Scanner;

public class Question10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        String view, edit, delete;

        if ((code & 1) != 0) {
            view = "Yes";
        } else {
            view = "No";
        }

        if ((code & 2) != 0) {
            edit = "Yes";
        } else {
            edit = "No";
        }

        if ((code & 4) != 0) {
            delete = "Yes";
        } else {
            delete = "No";
        }

        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s%n",
                code, view, edit, delete);

        sc.close();
    }
}