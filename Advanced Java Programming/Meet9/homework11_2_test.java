package Meet9;

public class homework11_2_test {
    public static void main(String[] args) {
            person_11_2 person = new person_11_2(
            "John Smith",
            "New York, USA",
            "+1-212-555-0101",
            "john.smith@email.com"
        );

        student_11_2 student = new student_11_2(
            "Emily Johnson",
            "London, UK",
            "+44-20-5555-0102",
            "emily.johnson@email.com",
            student_11_2.JUNIOR
        );

        employee_11_2 employee = new employee_11_2(
            "Michael Brown",
            "Toronto, Canada",
            "+1-416-555-0103",
            "michael.brown@email.com",
            "Office A",
            5000000
        );

        faculty_11_2 faculty = new faculty_11_2(
            "Sophia Williams",
            "Sydney, Australia",
            "+61-2-5550-0104",
            "sophia.williams@email.com",
            "Office B",
            8000000,
            "08:00 AM - 04:00 PM",
            "Professor"
        );

        staff_11_2 staff = new staff_11_2(
            "Daniel Wilson",
            "Singapore",
            "+65-5555-0105",
            "daniel.wilson@email.com",
            "Office C",
            4000000,
            "Administrative Assistant"
        );

        System.out.println(person.toString());
        System.out.println(student.toString());
        System.out.println(employee.toString());
        System.out.println(faculty.toString());
        System.out.println(staff.toString());
    }
}
