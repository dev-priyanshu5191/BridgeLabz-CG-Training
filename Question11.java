public class Question11 {
    public static void main(String[] args) {
        int a = 92, b = 88, c = 90;

        double percentage = (a + b + c) / 3.0;
        double score = percentage / 10.0;
        String standing;

        if (a < 40 || b < 40 || c < 40 || score < 4.0)
            standing = "Fail";
        else if (score >= 8.5 && a >= 50 && b >= 50 && c >= 50)
            standing = "First Division with Distinction";
        else if (score >= 6.0)
            standing = "First Division";
        else
            standing = "Pass";

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s",
                percentage, score, standing);
    }
}