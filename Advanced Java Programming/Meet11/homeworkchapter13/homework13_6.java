package Meet11.homeworkchapter13;

public class homework13_6 {
    public static void main(String[] args) {
        ComparableCircle circle1 = new ComparableCircle(5.0);
        ComparableCircle circle2 = new ComparableCircle(8.0);

        int result = circle1.compareTo(circle2);

        if (result > 0) {
            System.out.println("Circle 1 is bigger than " + circle2);
        } else if (result < 0) {
            System.out.println("Circle 2 is bigger than " + circle1);
        } else {
            System.out.println("Both circles have the same area.");
        }
    }
}