package Meet4;
import  java.util.*;
public class test1 {
    public static void main(String[] args) {
        int number=(int)(Math.random()*101);

        Scanner input=new Scanner(System.in);
        System.out.println("Guess a magic number between 0 and 100");

        while (true){
            System.out.println("\nEnter your guess: ");
            int guess=input.nextInt();

            if (guess==number){
                System.out.println("Yes, the number is "+number);
                break;
            }
            else if(guess>number)
                System.out.println("Your guess is too high");
            else
                System.out.println("Your guess is too low");
        }
        input.close();
    }
}
