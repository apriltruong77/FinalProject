
/**
 * The Citizen class contains methods determines a citisens first and last name
 *
 * @author April Truong
 * @version v1.0
 * @since 12/8/2025
 */
public class Citizen
{
    // instance variables - replace the example below with your own
    private String firstName;
    private String lastName;

    /**
     * No-arg onstructor for objects of class Citizen
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }
    
    /**
     * Constructor for objects of class Citizen
     * @param inFirst the first name of a citizen
     * @param inLast the last name of a citizen
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }
    
    /**
     * Setter for firstName
     * @param inFirst the first name of a citizen
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }
    
    /**
     * Getter for firstName
     * @return the first name of a citizen
     */
    public String getFirstName()
    {
        return firstName;
    }
    
    /**
     * Setter for lastName
     * @param inFirst the last name of a citizen
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }
    
    /**
     * Getter for lastName
     * @return the last name of a citizen
     */
    public String getLastName()
    {
        return lastName;
    }
    
    /**
     * toString that prints out firstName and lastName
     */
    public String toString()
    {
        String str = firstName + " " + lastName;
        return str;
    }
}