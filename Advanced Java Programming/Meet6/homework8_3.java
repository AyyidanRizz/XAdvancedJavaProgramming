package Meet6;
public class homework8_3 {
    public static void main(String[] args) {
        char[][] answers = {
            {'A', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'D', 'B', 'A', 'B', 'C', 'A', 'E', 'E', 'A', 'D'},
            {'E', 'D', 'D', 'A', 'C', 'B', 'E', 'E', 'A', 'D'},
            {'C', 'B', 'A', 'E', 'D', 'C', 'E', 'E', 'A', 'D'},
            {'A', 'B', 'D', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'B', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'B', 'A', 'K', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'E', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'}
        };
        char[] keys = {'D', 'B', 'D', 'C', 'C', 'D', 'A', 'E', 'A', 'D'};
        int[][] studentCorrectCounts = new int[answers.length][2];
        for (int i = 0; i < answers.length; i++) {
            int correctCount = 0;
            for (int j = 0; j < answers[i].length; j++) {
                if (answers[i][j] == keys[j]) {
                    correctCount++;
                }
            }
            studentCorrectCounts[i][0] = i;
            studentCorrectCounts[i][1] = correctCount;
        }
        for (int i = 0; i < studentCorrectCounts.length - 1; i++) {
            int currentMinIndex = i;
            int minCorrect = studentCorrectCounts[i][1];

            for (int j = i + 1; j < studentCorrectCounts.length; j++) {
                if (studentCorrectCounts[j][1] < minCorrect) {
                    minCorrect = studentCorrectCounts[j][1];
                    currentMinIndex = j;
                }
            }
            if (currentMinIndex != i) {
                int tempStudent = studentCorrectCounts[currentMinIndex][0];
                int tempCount = studentCorrectCounts[currentMinIndex][1];

                studentCorrectCounts[currentMinIndex][0] = studentCorrectCounts[i][0];
                studentCorrectCounts[currentMinIndex][1] = studentCorrectCounts[i][1];

                studentCorrectCounts[i][0] = tempStudent;
                studentCorrectCounts[i][1] = tempCount;
            }
        }
        for (int i = 0; i < studentCorrectCounts.length; i++) {
            System.out.println("Student " + studentCorrectCounts[i][0] + 
                "'s correct count is " + studentCorrectCounts[i][1]);
        }
    }
}
