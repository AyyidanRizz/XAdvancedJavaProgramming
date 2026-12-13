package Meet8;
public class listing10_4 {
    private String name;
    private int age;
    private double weight;
    private double height;
    public static final double KILOGRAMS_PRE_POUND=0.4539237;
    public static final double METERS_PER_INCH=0.0254;

    public listing10_4(String name, int age, double weight, double height){
        this.name=name;
        this.age=age;
        this.weight=weight;
        this.height=height;
    }
    public listing10_4(String name, double weight, double height){
        this(name, 20, weight, height);
    }
    public double getListing10_4(){
        double bmi=weight*KILOGRAMS_PRE_POUND/((height*METERS_PER_INCH)*(height*METERS_PER_INCH));
        return Math.round(bmi*100)/100.0;
    }
    public String getStatus(){
        double bmi=getListing10_4();
        if(bmi<18.5)
            return "Underweight";
        else if(bmi<25)
            return "Normal";
        else if(bmi<30)
            return "Overweight";
        else
            return "Obese";
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public double getWeight(){
        return weight;
    }
    public double getHeight(){
        return height;
    }

    public static void main(String[] args) {
        listing10_4 people1=new listing10_4("A", 25, 70, 160);
        listing10_4 people2=new listing10_4("B", 30, 80, 180);

        System.out.println("Name: "+people1.getName());
        System.out.println("Age: "+people1.getAge());
        System.out.println("Height: "+people1.getHeight());
        System.out.println("Weight: "+people1.getWeight());
        System.out.println("Status: "+people1.getStatus());

        System.out.println("------------------");

        System.out.println("Name: "+people2.getName());
        System.out.println("Age: "+people2.getAge());
        System.out.println("Height: "+people2.getHeight());
        System.out.println("Weight: "+people2.getWeight());
        System.out.println("Status: "+people2.getStatus());
        
    }
}
