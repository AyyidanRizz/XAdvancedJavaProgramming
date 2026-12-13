package Meet10;
public class homework12_1 {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println(
                "Usage: java Exercise12_01 operand1 operator operand2"
            );
            System.exit(1);
        }

        int num1 = 0;
        int num2 = 0;

        try {
            num1 = Integer.parseInt(args[0]);
        } catch (NumberFormatException ex) {
            System.out.println("Wrong Input: " + args[0]);
            System.exit(1);
        }

        try {
            num2 = Integer.parseInt(args[2]);
        } catch (NumberFormatException ex) {
            System.out.println("Wrong Input: " + args[2]);
            System.exit(1);
        }

        int result = 0;
        switch (args[1].charAt(0)) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
            case '.':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Cannot divide by zero");
                    System.exit(1);
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Wrong Operator: " + args[1]);
                System.exit(1);
        }

        System.out.println(args[0] + " " + args[1] + " " + args[2] + " = " + result);
    }
}
