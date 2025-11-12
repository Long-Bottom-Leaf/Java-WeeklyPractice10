package Term3.Java.WeeklyPractice.Week10;		// may need to be changed for proper package

// ****************************************************************
// ParseInts.java
//
// Reads a line of text and prints the integers in the line.  
//          
// ****************************************************************

import java.util.Scanner;

public class ParseInts {
    public static void main(String[] args) {
		int val, sum = 0;
		Scanner scan = new Scanner(System.in);

		System.out.println("\n Enter a line of text: ");
		Scanner scanLine = new Scanner(scan.nextLine());

		while (scanLine.hasNext()) {		
			try {
				val = Integer.parseInt(scanLine.next());
				sum += val;
			} catch (NumberFormatException error) {

			}
		}

		System.out.println("The sum of the integers on this line is " + sum);
    }

}

