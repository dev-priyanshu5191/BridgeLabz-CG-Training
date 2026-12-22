public class Question14 {
    public static void main(String[] args) {
        int hour = 22, minute = 45, duration = 195;

        int total = hour * 60 + minute + duration;

        int days = total / 1440;
        int arrivalHour = (total % 1440) / 60;
        int arrivalMinute = total % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)", arrivalHour, arrivalMinute, days);
    }
}