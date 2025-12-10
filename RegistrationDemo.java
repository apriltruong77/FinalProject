import java.util.Scanner;
import java.util.Arrays;
import java.io.*;
/**
 * The RegistrationDemo class demonstates the classes CarOwner and RegistrationMethods
 *
 * @author April Truong
 * @version v1.0
 * @since 12/9/2025
 */
public class RegistrationDemo
{
    public static void main (String[]args) throws IOException
    {
        RegistrationMethods dmv = new RegistrationMethods();
        
        dmv.setFileNames();
        int size = dmv.getArraySize();
        CarOwner[] ItState = new CarOwner[size];
        dmv.processTextToArray(ItState);
        dmv.printArrayToFile("List of Car Owners", ItState);
        CarOwner[] overdue = dmv.flagOverdueOwners(ItState);
        System.out.println("\n");
        dmv.printArrayToFile("Owners with Expired Registration", overdue);
        CarOwner [] almostDue = dmv.flagAlmostDueOwners(ItState);
        System.out.println("\n");
        dmv.printArrayToFile("Owners with registrations expiring in three months or less", almostDue);
        System.out.printf("You can retrieve the output file at: %s", dmv.getOutputFileName());
    }
}