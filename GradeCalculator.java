import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter mark for Subject 1: ");
        int sub1 = input.nextInt();

        System.out.print("Enter mark for Subject 2: ");
        int sub2 = input.nextInt();

        System.out.print("Enter mark for Subject 3: ");
        int sub3 = input.nextInt();

        double average = (sub1 + sub2 + sub3) / 3.0;

        String grade;

        if (average >= 75) {
            grade = "Distinction";
        } else if (average >= 60) {
            grade = "Merit";
        } else if (average >= 50) {
            grade = "Pass";
        } else {
            grade = "Fail";
        }

        System.out.println("\nAverage: " + average);
        System.out.println("Grade: " + grade);

        input.close();
    }
}