public class Question13 {
    public static void main(String[] args) {
        int paid = 2000, fare = 637;
        int change = paid - fare;
        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int n : notes) {
            int count = change / n;

            if (count > 0) {
                System.out.print(n + "x" + count);
                change %= n;

                if (change > 0)
                    System.out.print(" | ");
            }
        }
    }
}