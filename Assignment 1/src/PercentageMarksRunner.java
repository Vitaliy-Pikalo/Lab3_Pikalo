import java.util.Scanner;

public class PercentageMarksRunner {
    public static void main(String[] args) {
        float total_sweng311, total_sweng411, total_sweng431, total_cmpsc221;
        float obtained_sweng311, obtained_sweng411, obtained_sweng431, obtained_cmpsc221;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Total marks of Sweng 311: ");
        total_sweng311 = input.nextFloat();
        System.out.println("Enter Obtained marks of Sweng 311: ");
        obtained_sweng311 = input.nextFloat();

        System.out.println("Enter Total marks of Sweng 411: ");
        total_sweng411 = input.nextFloat();
        System.out.println("Enter Obtained marks of Sweng 411: ");
        obtained_sweng411 = input.nextFloat();

        System.out.println("Enter Total marks of Sweng 431: ");
        total_sweng431 = input.nextFloat();
        System.out.println("Enter Obtained marks of Sweng 431: ");
        obtained_sweng431 = input.nextFloat();

        System.out.println("Enter Total marks of Cmpsc 221: ");
        total_cmpsc221 = input.nextFloat();
        System.out.println("Enter Obtained marks of Cmpsc 221: ");
        obtained_cmpsc221 = input.nextFloat();

        PercentageMarks student1 = new PercentageMarks(
                total_sweng311, obtained_sweng311,
                total_sweng411, obtained_sweng411,
                total_sweng431, obtained_sweng431,
                total_cmpsc221, obtained_cmpsc221
        );

        student1.getValues();
        student1.getPercentageMarks();
        student1.computePercentage();
        student1.getPercentageMarks();
    }
}
