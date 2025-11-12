package Term3.Java.WeeklyPractice.Week10;       // may need to be changed for proper package

import java.util.Scanner;

public class Factorials {
    public static void main(String[] args) {
        String keepGoing = "y";
        Scanner scan = new Scanner(System.in);

        while (keepGoing.equals("y") || keepGoing.equals("Y")) {
            System.out.print("\n Enter an integer: ");
            int val = scan.nextInt();

            try {
                System.out.println("\n Factorial(" + val + ") = " + MathUtils.factorial(val));

            } catch (IllegalArgumentException error) {
                System.out.println("\n Error: " + error.getMessage());

            }

            System.out.print("\n Another factorial? (y/n) ");
            keepGoing = scan.next();
        }

        scan.close();
    }
}