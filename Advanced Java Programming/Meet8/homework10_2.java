package Meet8;

public class homework10_2 {
    private String name;
    private int age;
    private double weight;
    private double height;

    public homework10_2(String name, int age, double weight, double height){
        this.name=name;
        this.age=age;
        this.weight=weight;
        this.height=height;
    }
    public homework10_2(String name, int age, double weight, double feet, double inches){
        this.name=name;
        this.age=age;
        this.weight=weight;
        double totalInches=feet*12+inches;
        this.height=totalInches*0.0254;
    }
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }
    public double getHomework10_2(){
        final double KILOGRAMS_PER_POUND = 0.45359237;
        double bmi = weight * KILOGRAMS_PER_POUND / ((height) * (height));
        return bmi;
    }
}
