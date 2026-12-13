package Meet7;

class Rectangle{
    double width=1;
    double height=1;

    public Rectangle(){

    }
    public  Rectangle(double newWidth, double newHeight){
        width=newWidth;
        height=newHeight;
    }
    public double getArea(){
        return width*height;
    }
    public double getPerimeter(){
        return 2*(width+height);
    }
}

public class homework9_1 {
    public static void main(String[] args) {
        Rectangle rect1=new Rectangle(4,40);
        Rectangle rect2=new Rectangle(3.5,35.9);

        System.out.println("--Rectangle 1--");
        System.out.println("Width = "+rect1.width);
        System.out.println("Height = "+rect1.height);
        System.out.println("Area = "+rect1.getArea());
        System.out.println("Perimeter = "+rect1.getPerimeter());

        System.out.println("--Rectangle 2--");
        System.out.println("Width = "+rect2.width);
        System.out.println("Height = "+rect2.height);
        System.out.println("Area = "+rect2.getArea());
        System.out.println("Perimeter = "+rect2.getPerimeter());
    }
}
