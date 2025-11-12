package Term3.Java.WeeklyPractice.Week10;       // may need to be changed for proper package

// ****************************************************************
// MathUtils.java
//
// Provides static mathematical utility functions.
//          
// ****************************************************************

public class MathUtils {
    //-------------------------------------------------------------
    // Returns the factorial of the argument given
    //-------------------------------------------------------------
    public static int factorial(int numb) throws IllegalArgumentException {
        if (numb < 0)
            throw new IllegalArgumentException("Factorial is not defined for negative numbers: " + numb);

        if (numb > 16)
            throw new IllegalArgumentException("Factorial input too large (must be <= 16): " + numb);

        int fact = 1;

        for (int i = numb; i > 0; i--)
            fact *= i;
            
        return fact;
    }
}