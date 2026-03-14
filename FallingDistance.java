import java.util.Scanner;
/**
 * This java app calculate the falling distance of an object using a loop and 
 * a method which will return the distance in meters of the object during a 
 * time interval consisting of seconds.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 3/13/2026, (Amelia Durand, v1.2)
 * @version v1.2
 */
public class FallingDistance
{
    // Constant for gravitational acceleration (m/s^2)
    public static final double ACCELERATION = 9.8;

    /**
     * The main method prompts the user for the number of seconds
     * and uses a loop to display the falling distance for each second.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Please enter how many seconds to compute: ");
        int seconds = keyboard.nextInt();

        // Display column headers
        System.out.println("Time(secs)   Distance(m)");
        System.out.println("=========    ===========");

        // Loop from 1 through the user-entered seconds
        for (int i = 1; i <= seconds; i++)
        {
            // Call method to calculate distance
            double distance = getDistance(i);

            // Print formatted output with one decimal place
            System.out.printf("%-12d %.1f%n", i, distance);
        }

        keyboard.close();
    }

    /**
     * The getDistance method calculates the falling distance
     * of an object based on the time it has been falling.
     *
     * Formula used: d = 0.5 * g * t^2
     *
     * @param seconds The amount of time the object has been falling (in seconds)
     * @return The distance the object has fallen (in meters)
     */
    public static double getDistance(int seconds)
    {
        double distance;

        distance = 0.5 * ACCELERATION * Math.pow(seconds, 2);

        return distance;
    }
}