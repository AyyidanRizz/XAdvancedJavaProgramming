package Meet4;

import java.util.Scanner;

public class homework5_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        int numberOfLines = input.nextInt();

        for (int row = 1; row <= numberOfLines; row++) {
            for (int space = 1; space <= numberOfLines - row; space++) {
                System.out.print("   ");
            }
            for (int left = row; left >= 1; left--) {
                System.out.printf("%3d", left);
            }
            for (int right = 2; right <= row; right++) {
                System.out.printf("%3d", right);
            }
            System.out.println();
        }
        input.close();
    }
}