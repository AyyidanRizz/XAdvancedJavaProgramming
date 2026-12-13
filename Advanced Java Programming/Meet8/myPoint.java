package Meet8;
public class myPoint {
    public static void main(String[] args) {
        homework10_4 p1 = new homework10_4();
        homework10_4 p2 = new homework10_4(10, 30.5);

        System.out.println("Point 1: (" + p1.getX() + ", " + p1.getY() + ")");
        System.out.println("Point 2: (" + p2.getX() + ", " + p2.getY() + ")");
        System.out.println("Distance between p1 and p2: " + p1.distance(p2));
    }
}
