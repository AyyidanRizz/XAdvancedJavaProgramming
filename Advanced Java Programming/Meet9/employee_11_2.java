package Meet9;
public class employee_11_2 extends person_11_2 {
    private String office;
    private double salary;
    private myDate_11_2 dateHired;

    public employee_11_2() {
        dateHired = new myDate_11_2();
    }

    public employee_11_2(String name, String address,
                    String phoneNumber, String emailAddress,
                    String office, double salary) {

        super(name, address, phoneNumber, emailAddress);

        this.office = office;
        this.salary = salary;
        this.dateHired = new myDate_11_2();
    }

    public String getOffice() {
        return office;
    }

    public double getSalary() {
        return salary;
    }

    public myDate_11_2 getDateHired() {
        return dateHired;
    }

    public void setOffice(String office) {
        this.office = office;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDateHired(myDate_11_2 dateHired) {
        this.dateHired = dateHired;
    }

    @Override
    public String toString() {
        return "Employee: " + getName();
    }
}
