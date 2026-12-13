package Meet9;

import java.time.LocalDate;

public class myDate_11_2 {
    private int year;
    private int month;
    private int day;

    public myDate_11_2() {
        LocalDate today = LocalDate.now();

        year = today.getYear();
        month = today.getMonthValue();
        day = today.getDayOfMonth();
    }

    public myDate_11_2(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }
}
