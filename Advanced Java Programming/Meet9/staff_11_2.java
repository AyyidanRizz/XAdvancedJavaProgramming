package Meet9;

public class staff_11_2 extends employee_11_2 {
    private String title;

    public staff_11_2() {
    }

    public staff_11_2(String name, String address,
                 String phoneNumber, String emailAddress,
                 String office, double salary,
                 String title) {

        super(name, address, phoneNumber, emailAddress,
              office, salary);

        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Staff: " + getName();
    }
}
