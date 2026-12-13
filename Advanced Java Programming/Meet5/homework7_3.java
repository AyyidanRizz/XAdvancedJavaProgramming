package Meet5;
import java.util.Scanner;

public class homework7_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] counts = new int[101];
        System.out.print("Enter the integers between 1 and 100: ");
        int number = input.nextInt();
        while (number != 0) {
            if (number >= 1 && number <= 100) {
                counts[number]++;
            }
            number = input.nextInt();
        }
        for (int i = 1; i < counts.length; i++) {
            if (counts[i] > 0) {
                System.out.println(i + " occurs " + counts[i] + 
                    (counts[i] == 1 ? " time" : " times"));
            }
        }
        input.close();
    }
}
