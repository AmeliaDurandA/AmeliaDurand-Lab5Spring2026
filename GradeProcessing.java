import java.util.Scanner;
import java.io.*; 
/**
 * This program will read values from a text input file, and determine the
 * number for grades A's, B's, C's, D's, F's, the lowest score, the highest
 * score, and the average.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 3/13/2026, (Amelia Durand, v2.5)
 * @version v2.5
 */
public class GradeProcessing
{

    /**
     * Main method that calls helper methods to get file names
     * and process the grade data.
     *
     * @param args Command line arguments (not used)
     * @throws IOException Handles file input/output exceptions
     */
    public static void main(String[] args) throws IOException
    {
        String inFile;
        String outFile;

        inFile = getInFile();
        outFile = getOutFile();

        processFile(inFile, outFile);

        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + outFile);
    }


    /**
     * Prompts the user for the input file name and verifies that
     * the file exists before returning the file path.
     *
     * @return The valid input file path
     * @throws IOException Handles file input/output exceptions
     */
    public static String getInFile() throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        String fileName;
        File file;

        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();

        file = new File(fileName);

        while (!file.exists())
        {
            System.out.println("Input file cannot be found.");
            System.out.print("Enter the name of the input file again: ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }

        return fileName;
    }


    /**
     * Prompts the user for the output file name.
     * The file will be created or overwritten.
     *
     * @return The output file path
     */
    public static String getOutFile()
    {
        Scanner keyboard = new Scanner(System.in);
        String fileName;

        System.out.print("Enter the name of the output file (ie output.txt): ");
        fileName = keyboard.nextLine();

        return fileName;
    }


    /**
     * Reads grade sets from the input file, calculates statistics
     * for each set, and writes the results to the output file.
     *
     * @param inFile Path to the input file
     * @param outFile Path to the output file
     * @throws IOException Handles file input/output exceptions
     */
    public static void processFile(String inFile, String outFile) throws IOException
    {
        Scanner inputFile = new Scanner(new File(inFile));
        PrintWriter outputFile = new PrintWriter(outFile);

        int setNumber = 1;

        while (inputFile.hasNextLine())
        {
            Scanner lineReader = new Scanner(inputFile.nextLine());

            int total = 0;
            int count = 0;
            int min = 0;
            int max = 0;

            int numA = 0;
            int numB = 0;
            int numC = 0;
            int numD = 0;
            int numF = 0;

            outputFile.println("Set " + setNumber + " of grades calculated");

            if (lineReader.hasNextInt())
            {
                int grade = lineReader.nextInt();

                if (grade != -1)
                {
                    min = grade;
                    max = grade;
                }

                while (grade != -1)
                {
                    if (grade < min)
                        min = grade;

                    if (grade > max)
                        max = grade;

                    total += grade;
                    count++;

                    if (grade >= 90)
                        numA++;
                    else if (grade >= 80)
                        numB++;
                    else if (grade >= 70)
                        numC++;
                    else if (grade >= 60)
                        numD++;
                    else
                        numF++;

                    if (lineReader.hasNextInt())
                        grade = lineReader.nextInt();
                    else
                        break;
                }
            }

            if (count == 0)
            {
                outputFile.println("No grades to average");
            }
            else
            {
                double avg = (double) total / count;

                outputFile.println("Number of As: " + numA);
                outputFile.println("Number of Bs: " + numB);
                outputFile.println("Number of Cs: " + numC);
                outputFile.println("Number of Ds: " + numD);
                outputFile.println("Number of Fs: " + numF);
                outputFile.println("The high score was: " + max);
                outputFile.println("The low score was: " + min);
                outputFile.printf("The avg score is: %.1f%n", avg);
            }

            setNumber++;
        }

        inputFile.close();
        outputFile.close();
    }
}