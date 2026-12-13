package Meet2;

import java.util.Scanner;

public class homework2_8 {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the time zone offset to GMT: ");
        int timeZoneOffset = input.nextInt();
        long totalMilliseconds = System.currentTimeMillis();
        long totalSeconds = totalMilliseconds / 1000;
        long currentSecond = totalSeconds % 60;
        long totalMinutes = totalSeconds / 60;
        long currentMinute = totalMinutes % 60;
        long totalHours = totalMinutes / 60;
        long currentHour = totalHours % 24;

        currentHour = currentHour + timeZoneOffset;
        
        if (currentHour >= 24) {
            currentHour = currentHour % 24;
        } else if (currentHour < 0) {
            currentHour = (currentHour % 24) + 24;
        }
        System.out.println("The current time is " + currentHour + ":"
                + currentMinute + ":" + currentSecond);
        input.close();
    }
}
