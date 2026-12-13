package Meet8;
public class myInterger {
    public static void main(String[] args) {
        homework10_3 num1 = new homework10_3(7);
        homework10_3 num2 = new homework10_3(24);

        System.out.println("=== Testing Instance Methods (num1 = " + num1.getValue() + ") ===");
        System.out.println("Is even?  : " + num1.isEven());
        System.out.println("Is odd?   : " + num1.isOdd());
        System.out.println("Is prime? : " + num1.isPrime());

        System.out.println("\n=== Testing Static Methods (number = 15) ===");
        System.out.println("Is 15 even?  : " + homework10_3.isEven(15));
        System.out.println("Is 15 odd?   : " + homework10_3.isOdd(15));
        System.out.println("Is 15 prime? : " + homework10_3.isPrime(15));

        System.out.println("\n=== Testing Static Methods (object num2 = " + num2.getValue() + ") ===");
        System.out.println("Is num2 even?  : " + homework10_3.isEven(num2));
        System.out.println("Is num2 odd?   : " + homework10_3.isOdd(num2));
        System.out.println("Is num2 prime? : " + homework10_3.isPrime(num2));

        System.out.println("\n=== Testing Equals Methods ===");
        System.out.println("Does num1 equal 7?    : " + num1.equals(7));
        System.out.println("Does num1 equal num2? : " + num1.equals(num2));

        System.out.println("\n=== Testing parseInt Methods ===");
        char[] charArray = {'1', '2', '3', '4'};
        System.out.println("Result of parseInt(char[]): " + homework10_3.parseInt(charArray));
        System.out.println("Result of parseInt(String): " + homework10_3.parseInt("5678"));
    }
}