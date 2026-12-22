public class Question15 {
    public static void main(String[] args) {
        boolean fragile = true, perishable = false, express = true;
        int distance = 250, score = 0;
        String tier;

        if (fragile) score += 40;
        if (perishable) score += 50;
        if (express) score += 30;
        if (distance > 200) score += 20;

        if (score >= 80)
            tier = "Tier-1 Urgent";
        else if (score >= 40)
            tier = "Tier-2 Fast";
        else
            tier = "Tier-3 Standard";

        System.out.printf("Priority Score: %d | Tier: %s", score, tier);
    }
}