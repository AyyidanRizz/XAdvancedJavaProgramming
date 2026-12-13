package Meet9;

public class faculty_11_2 extends employee_11_2{
    private String officeHours;
    private String rank;

    public faculty_11_2() {
    }

    public faculty_11_2(String name, String address,
                   String phoneNumber, String emailAddress,
                   String office, double salary,
                   String officeHours, String rank) {

        super(name, address, phoneNumber, emailAddress,
              office, salary);

        this.officeHours = officeHours;
        this.rank = rank;
    }

    public String getOfficeHours() {
        return officeHours;
    }

    public String getRank() {
        return rank;
    }

    public void setOfficeHours(String officeHours) {
        this.officeHours = officeHours;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Faculty: " + getName();
    }
}
