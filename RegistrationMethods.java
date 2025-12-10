import java.util.Scanner;
import java.util.Arrays;
import java.io.*;
/**
 * The Registration class contains methods that process inputFileName, print it, and finds overdue and almost due licenses
 *
 * @author April Truong
 * @version v1.2
 * @since 12/8/2025
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    private final int REG_MONTH = 4;
    private final int REG_YEAR = 2025;

    /**
     * 1) create a file (referenced by file) and asks user to input a file they want processed, if the file doesn't exist, 
     * while pit which forces a user to input a file name that exists
     * 2) create a file (referenced by output file) asks user to input the output file name, if the file doesn't exist, 
     * while pit forces a user to input a output file name that exists
     */
    public void setFileNames()
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the location of the csv file to be processed (ex: registration.csv)");
        inputFileName = keyboard.nextLine();

        File file = new File(inputFileName);

        while (!(file.exists()))
        {
            System.out.print("Enter the location of the csv file (ex: registration.csv)");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }

        System.out.print("Enter the location of the output file (ex: output.txt)");
        outputFileName = keyboard.nextLine();

        File outputFile = new File(outputFileName);

        while (!(outputFile.exists()))
        {
            System.out.print("Enter the location of the csv file (ex: output.txt)");
            outputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }
    }

    /**
     * Reads a file and sees how many lines there are through int accumulator
     * @return the number of lines in a file
     */
    public int getArraySize() throws IOException
    {
        int accumulator = 0;

        File file = new File(inputFileName);
        Scanner fileScanner = new Scanner(file);

        fileScanner.nextLine();

        while(fileScanner.hasNextLine())
        {
            accumulator++;
            fileScanner.nextLine();
        }
        fileScanner.close();
        return accumulator;
    }

    /**
     * 1) create a new file and scanner that references file
     * 2) skip the header in inputFileName
     * 3) while loop that runs until there are no more lines, splits each line in inputFileName to get elements that are placed into String[] regInfo
     * 4) variables lastName, firstName, license, month, and year created to reference appropriate elements (ex: in the line, last name comes first, so lastName is assigned to regInfo[0])
     * 5) create new CarOwner object called owner and call upon the constructor
     * 6) assign inArray[element] to owner, and increase element
     * 7) close the scanner
     * 
     * @param inArray The CarOwner object
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        int element = 0;
        
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);
        
        inputStream.nextLine();          
        while (inputStream.hasNextLine())
        {
            String line = inputStream.nextLine();
            String[] regInfo = line.split(",");

            String lastName = regInfo[0];
            String firstName = regInfo[1];
            String license = regInfo[2];
            int month = Integer.parseInt(regInfo[3]);
            int year = Integer.parseInt(regInfo[4]);

            CarOwner owner = new CarOwner(firstName, lastName, license, month, year);

            inArray[element] = owner;
            element++;
        }
        inputStream.close();
    }
    
    /**
     * 1) create a new FileWriter object (fwriter)and PrintWriter object (outputFile)
     * 2) print inMsg to the outputFile
     * 3) for loop that iterates for each element in inArray, prints inArray at each element to outputFile
     * 4) close outputFile
     * 
     * @param inMsg the message a user wants to display
     * @param inArray a CarOwner object
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
    {
        FileWriter fwriter = new FileWriter(outputFileName, true);
        PrintWriter outputFile = new PrintWriter(fwriter);
        
        outputFile.println(inMsg);
        
        for(int i = 0; i<inArray.length; i++)
        {
            outputFile.println(inArray[i]);
        }
        outputFile.close();
    }
    
    /**
     * 1) create int element to count how many times a car has an overdue license
     * 2) for loop that calculates how many months have passed since registration for each owner
     * 3) if more than 12 months has passed, increase element
     * 4) create a new CarOwner object (overdueArray)to store overdue owners
     * 5) create int index for overdueArray
     * 6) for loop that calculates how many months have passed since registration for each owner
     * 7) if more than 12 months has passed, assign inArray[i] to overdueArray[index]
     * 8) increase index and repeat
     * 
     * @return a CarOwner array object which contains owners who have an overdue license
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int element = 0;
        for(int i = 0; i<inArray.length; i++)
        {
            int monthSince = ((REG_YEAR - inArray[i].getYear()) * 12) + (REG_MONTH - inArray[i].getMonth());
            if(monthSince > 12)
            {
                element++;
            }
        }
        
        CarOwner[] overdueArray = new CarOwner[element];
        int index = 0;
        for(int i = 0; i<inArray.length; i++)
        {
            int monthSince = ((REG_YEAR - inArray[i].getYear()) * 12) + (REG_MONTH - inArray[i].getMonth());
            if(monthSince > 12)
            {
                overdueArray[index] = inArray[i];
                index++;
            }
        }
        return overdueArray;
    }
    
    /**
     * 1) create int element to count how many times a car has an almost due license
     * 2) for loop that calculates how many months have passed since registration for each owner
     * 3) if between 10 and 12 months has passed, increase element
     * 4) create a new CarOwner object (almostDueArray)to store almost due owners
     * 5) create int index for almostDueArray
     * 6) for loop that calculates how many months have passed since registration for each owner
     * 7) if between 10 and 12 months has passed, assign inArray[i] to almostDueArray[index]
     * 8) increase index and repeat
     * 
     * @return a CarOwner array object which contains owners who have an almost due license
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int element = 0;
        for(int i = 0; i<inArray.length; i++)
        {
            int monthSince = ((REG_YEAR - inArray[i].getYear()) * 12) + (REG_MONTH - inArray[i].getMonth());
            if(monthSince >= 10 && monthSince <= 12)
            {
                element++;
            }
        }
        
        CarOwner[] almostDueArray = new CarOwner[element];
        int index = 0;
        for(int i = 0; i<inArray.length; i++)
        {
            int monthSince = ((REG_YEAR - inArray[i].getYear()) * 12) + (REG_MONTH - inArray[i].getMonth());
            if(monthSince >= 10 && monthSince <= 12)
            {
                almostDueArray[index] = inArray[i];
                index++;
            }
        }
        return almostDueArray;
    }
    
    /**
     * Getter for outputFileName
     * @return the name of the output file
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}