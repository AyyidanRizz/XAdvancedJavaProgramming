package Meet8;

public class bmi {
    public static void main(String[] args) {
        homework10_2 bmi1 = new homework10_2("Andy", 20, 140, 5, 9);
        
        System.out.println("--- Data BMI 1 ---");
        System.out.println("Name   : " + bmi1.getName());
        System.out.println("Age   : " + bmi1.getAge());
        System.out.println("Weight  : " + bmi1.getWeight() + " pounds");
        System.out.println("Height : " + bmi1.getHeight() + " meter");
        System.out.println("BMI    : " + bmi1.getHomework10_2());

        System.out.println();

        homework10_2 bmi2 = new homework10_2("Mary", 22, 120, 1.65);
        
        System.out.println("--- Data BMI 2 ---");
        System.out.println("Name   : " + bmi2.getName());
        System.out.println("Age   : " + bmi2.getAge());
        System.out.println("Weight  : " + bmi2.getWeight() + " pounds");
        System.out.println("Height : " + bmi2.getHeight() + " meter");
        System.out.println("BMI    : " + bmi2.getHomework10_2());
    }
}