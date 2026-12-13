package Meet6;
public class homework8_4 {
    public static void main(String[] args) {
        int[][] hours = {
            {2, 4, 3, 4, 5, 8, 8},
            {7, 3, 4, 3, 3, 4, 4},
            {3, 3, 4, 3, 3, 2, 2},
            {9, 3, 4, 7, 3, 4, 1},
            {3, 5, 4, 3, 6, 3, 8},
            {3, 4, 4, 6, 3, 4, 4},
            {3, 7, 4, 8, 3, 8, 4},
            {6, 3, 5, 9, 2, 7, 9}
        };
        int[][] employeeTotalHours = new int[hours.length][2];
        for (int i = 0; i < hours.length; i++) {
            int total = 0;
            for (int j = 0; j < hours[i].length; j++) {
                total += hours[i][j];
            }
            employeeTotalHours[i][0] = i;
            employeeTotalHours[i][1] = total;
        }
        for (int i = 0; i < employeeTotalHours.length - 1; i++) {
            int maxIndex = i;
            int maxHours = employeeTotalHours[i][1];
            for (int j = i + 1; j < employeeTotalHours.length; j++) {
                if (employeeTotalHours[j][1] > maxHours) {
                    maxHours = employeeTotalHours[j][1];
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                int tempEmployee = employeeTotalHours[maxIndex][0];
                int tempHours = employeeTotalHours[maxIndex][1];

                employeeTotalHours[maxIndex][0] = employeeTotalHours[i][0];
                employeeTotalHours[maxIndex][1] = employeeTotalHours[i][1];

                employeeTotalHours[i][0] = tempEmployee;
                employeeTotalHours[i][1] = tempHours;
            }
        }
        for (int i = 0; i < employeeTotalHours.length; i++) {
            System.out.println("Employee " + employeeTotalHours[i][0] + 
                "'s total hours is " + employeeTotalHours[i][1]);
        }
    }
}
