package Meet11.homeworkchapter13;

public class homework13_7 {
    public static void main(String[] args) {
        geometricObject[] objects = {
            new Square(2.0),
            new circle(3.0),
            new Square(5.0),
            new circle(1.5),
            new Square(4.0)
        };

        for (int i = 0; i < objects.length; i++) {
            System.out.println("Object " + (i + 1) + " area: " + objects[i].getArea());

            if (objects[i] instanceof Colorable) {
                ((Colorable) objects[i]).howToColor();
            }
        }
    }
}