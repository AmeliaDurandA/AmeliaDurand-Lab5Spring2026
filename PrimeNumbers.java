import java.util.Scanner;
/**
 * This program will determine whether the original number input is or is not
 * a prime number, as well as ask the user if they want to calculate another
 * number following each run.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 3/13/2026, (Amelia Durand, v2.0)
 * @version v2.0
 */
public class PrimeNumbers
{

    /**
     * The main method prompts the user to enter a number
     * greater than 2 and determines if the number is prime
     * by calling the testForPrime method. The user is then
     * asked if they would like to test another number.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        int number;
        String answer;

        do
        {
            // Prompt user for number
            System.out.print("Enter a whole number > 2 (ie 19) to test if prime: ");
            number = keyboard.nextInt();

            // Call method to test for prime
            boolean result = testForPrime(number);

            // Display result
            if (result)
                System.out.println(number + " is prime");
            else
                System.out.println(number + " is not prime");

            // Ask user if they want to test another number
            System.out.print("Enter yes to test another number, no to quit: ");
            answer = keyboard.next();

        } 
        while (answer.equalsIgnoreCase("yes"));

        keyboard.close();
    }


    /**
     * The testForPrime method determines whether a number
     * is a prime number.
     *
     * It checks if the number is divisible by any value
     * from 2 up to half of the number. If a divisor is found,
     * the number is not prime.
     *
     * @param number The integer value to test for primality
     * @return true if the number is prime, false otherwise
     */
    public static boolean testForPrime(int number)
    {
        boolean isPrime = true;

        int i = 2;

        // Check divisibility up to number/2
        while (isPrime && i <= number / 2)
        {
            if (number % i == 0)
                isPrime = false;
            else
                i++;
        }

        return isPrime;
    }
}