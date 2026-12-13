package Meet9;

public class student_11_2 extends person_11_2 {
    public static final int FRESHMAN = 1;
    public static final int SOPHOMORE = 2;
    public static final int JUNIOR = 3;
    public static final int SENIOR = 4;

    private int classStatus;

    public student_11_2() {
    }

    public student_11_2(String name, String address,
                   String phoneNumber, String emailAddress,
                   int classStatus) {

        super(name, address, phoneNumber, emailAddress);
        this.classStatus = classStatus;
    }

    public int getClassStatus() {
        return classStatus;
    }

    public void setClassStatus(int classStatus) {
        this.classStatus = classStatus;
    }

    @Override
    public String toString() {
        return "Student: " + getName();
    }
}
