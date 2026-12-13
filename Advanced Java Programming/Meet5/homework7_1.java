package Meet5;
import java.util.Scanner;

public class homework7_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numOfStudents = input.nextInt();

        int[] scores = new int[numOfStudents];
        int best = 0;
        System.out.print("Enter " + numOfStudents + " scores: ");
        for (int i = 0; i < numOfStudents; i++) {
            scores[i] = input.nextInt();
            if (i == 0 || scores[i] > best) {
                best = scores[i];
            }
        }
        for (int i = 0; i < numOfStudents; i++) {
            char grade;
            if (scores[i] >= best - 10) {
                grade = 'A';
            } else if (scores[i] >= best - 20) {
                grade = 'B';
            } else if (scores[i] >= best - 30) {
                grade = 'C';
            } else if (scores[i] >= best - 40) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.println("Student " + i + " score is " + scores[i] + " and grade is " + grade);
        }
        
        input.close();
    }
}
