package Meet10;

import java.util.Scanner;

public class homework12_3 {
    public static void main(String[] args) {
        // 1. Membuat array dengan 100 integer acak
        int[] numbers = new int[100];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 1000); // bilangan acak 0 - 999
        }

        // 2. Meminta input indeks dari pengguna
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the index of the array (0 - 99): ");

        try {
            int index = input.nextInt();
            System.out.println("The element at index " + index + " is " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Out of Bounds");
        } finally {
            input.close();
        }
    }
}
