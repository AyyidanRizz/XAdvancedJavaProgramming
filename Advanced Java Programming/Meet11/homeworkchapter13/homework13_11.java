package Meet11.homeworkchapter13;

public class homework13_11 {
    public static void main(String[] args) {
        Octagon oct1 = new Octagon(5);

        System.out.println("Area: " + oct1.getArea());
        System.out.println("Perimeter: " + oct1.getPerimeter());

        Octagon oct2 = (Octagon) oct1.clone();

        int result = oct1.compareTo(oct2);
        if (result == 0) {
            System.out.println("oct1 and oct2 are equal in area (compareTo returned 0).");
        } else if (result > 0) {
            System.out.println("oct1 is larger than oct2.");
        } else {
            System.out.println("oct1 is smaller than oct2.");
        }
    }
}