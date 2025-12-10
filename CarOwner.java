
/**
 * The CarOwner class contains methods that determines a car owners license and the month and year of a license
 *
 * @author April Truong
 * @version v1.0
 * @since 12/8/2025
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * No-arg constructor for objects of class CarOwner
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }
    
    /**
     * Constructor for objects of class CarOwner
     * @param inFirst the first name of a citizen
     * @param inLast the last name of a citizen
     * @param inLicense the lisense of a car owner
     * @param inMonth the month a license ends
     * @param inYear the year a lisense ends
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }
    
    /**
     * Setter for license
     * @param inLicense license of a citizen
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }
    
    /**
     * Getter for license
     * @return the license of a car owner
     */
    public String getLicense()
    {
        return license;
    }
    
    /**
     * Setter for month
     * @param inMonth the month a license expires
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }
    
    /**
     * Getter for month
     * @return the month a license expires
     */
    public int getMonth()
    {
        return month;
    }
    
    /**
     * Setter for year
     * @param inYear the year a license expires
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }
    
    /**
     * Getter for year
     * @return the year that a license expires
     */
    public int getYear()
    {
        return year;
    }
    
    /**
     * Overrides the Citizen toString to print CarOwner
     */
    @Override
    public String toString()
    {
        String str = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
        return str;
    }
}
