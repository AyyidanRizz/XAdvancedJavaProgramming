package Meet10;

import java.util.Scanner;

public class InputMismacthExpectionDemo {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        boolean continueInput=true;

        do{
            try{
                System.out.print("Enter an integer: ");
                int number=input.nextInt();

                System.out.println("The number entered is "+number);

                continueInput=false;
            }
            
        }
    }
}
