import java.util.Scanner;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        PrintStream output = System.out;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number Of Students:");
        int numberOfStudents = input.nextInt();
        int[] studentGrades = new int[numberOfStudents];
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.print("Enter Grade Of Student " + (i + 1) + ":");
            int StudentGrade = input.nextInt();
            studentGrades[i] = StudentGrade;

        }
        int passedCounter = 0;
        int failedCounter = 0;
        for (int i = 0; i < numberOfStudents; i++) {
            String grade = studentGrades[i] >= 90 ? "A" : studentGrades[i] >= 80 ? "B" : "C";
            passedCounter += studentGrades[i] >= 50 ? 1 : 0;
            failedCounter += studentGrades[i] < 50 ? 1 : 0;
            output.println("Student " + (i + 1) + ":" + studentGrades[i] + " -> " + grade);

        }
        int max = studentGrades[0];
        int min = studentGrades[0];
        Double sum = 0.0;
        for (int i = 0; i < numberOfStudents; i++) {
            if (max < studentGrades[i]) {
                max = studentGrades[i];
            }
            if (min > studentGrades[i]) {
                min = studentGrades[i];
            }
            sum += studentGrades[i];
        }
        Double avg = sum / numberOfStudents;

        output.println("Highest:" + max);
        output.println("MIN:" + min);
        output.println("AVG:" + avg);
        output.println("Passed Counter:" + passedCounter);
        output.println("Failed Counter:" + failedCounter);
        output.println("test");
        input.close();

    }
}