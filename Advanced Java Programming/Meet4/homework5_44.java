package Meet4;

import java.util.Scanner;

public class homework5_44 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter an interger: ");
        short n=input.nextShort();

        System.out.println("The bits are: ");
        for (int i=15;i>=0;i--){
            int bit=(n>>i)&1;
            System.out.println(bit);
        }
        System.err.println();
        input.close();
    }
}