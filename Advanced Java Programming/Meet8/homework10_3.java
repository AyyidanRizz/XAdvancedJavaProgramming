package Meet8;
public class homework10_3 {
    private int value;
    public homework10_3(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }
    public boolean isEven() {
        return value % 2 == 0;
    }
    public boolean isOdd() {
        return value % 2 != 0;
    }
    public boolean isPrime() {
        if (value <= 1) return false;
        for (int i = 2; i <= Math.sqrt(value); i++) {
            if (value % i == 0) return false;
        }
        return true;
    }
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }
    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static boolean isEven(homework10_3 o) {
        return o.isEven();
    }
    public static boolean isOdd(homework10_3 o) {
        return o.isOdd();
    }
    public static boolean isPrime(homework10_3 o) {
        return o.isPrime();
    }
    public boolean equals(int n) {
        return this.value == n;
    }
    public boolean equals(homework10_3 o) {
        return o.value == this.value;
    }
    public static int parseInt(char[] chars) {
        int result = 0;
        for (int i = 0; i < chars.length; i++) {
            result = result * 10 + (chars[i] - '0');
        }
        return result;
    }
    public static int parseInt(String s) {
        return Integer.parseInt(s);
    }
}
