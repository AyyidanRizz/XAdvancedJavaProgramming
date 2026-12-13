package Meet4;

import java.util.Scanner;

public class homework5_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int positives = 0;
        int negatives = 0;
        int count = 0;
        double total = 0;

        System.out.print("Enter an integer, the input ends if it is 0: ");
        int number = input.nextInt();
        if (number == 0) {
            System.out.println("No numbers are entered except 0");
        } else {
            while (number != 0) {
                if (number > 0) {
                    positives++;
                } else if (number < 0) {
                    negatives++;
                }
                total += number;
                count++;
                number = input.nextInt();
            }
            double average = total / count;

            System.out.println("The number of positives is " + positives);
            System.out.println("The number of negatives is " + negatives);
            System.out.println("The total is " + total);
            System.out.println("The average is " + average);
        }
        input.close();
    }
}