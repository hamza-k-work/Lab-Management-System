public class Lab
{
private String id;
private static int counter=0;
private final static String ID_PREFIX = "LAB-" ;
private String universityName;
private String departmentName;
private String sectionName;
private String labName;
private int    totalComputer; 
private int    bookedComputer;
private Date   labDate;

public Lab()
{
this("unknown");   
}

public Lab(String universityName)
{
this(universityName,"unknown");}

public Lab (String universityName, String departmentName)
{
this(universityName, departmentName, "unknown");}

public Lab (String universityName, String departmentName, String sectionName)
{
this(universityName, departmentName,sectionName, "unknown", 0, 0, new Date(1,1,2000 ));}

public Lab(String universityName, String departmentName, String sectionName,
               String labName, int totalComputer, int bookedComputer, Date labDate) {

   this.id = generateID();
   this.universityName = universityName;
   this.departmentName = departmentName;
   this.sectionName = sectionName;
   this.labName = labName;

   setTotalComputer(totalComputer);
   setBookedComputer(bookedComputer);

    // Composition
   this.labDate = new Date(labDate);
    }

    // Copy Constructor
    public Lab(Lab other) {
    this.id = generateID();
    this.universityName = other.universityName;
    this.departmentName = other.departmentName;
    this.sectionName = other.sectionName;
    this.labName = other.labName;
    this.totalComputer = other.totalComputer;
    this.bookedComputer = other.bookedComputer;
    this.labDate = new Date(other.labDate);
    }
private String generateID() {
counter++;
return ID_PREFIX + counter;
}

 // Setters with validation
    public void setTotalComputer(int totalComputer) {
        if (totalComputer < 0)
            System.out.println("Total computers cannot be negative");
        else
            this.totalComputer = totalComputer;
    }

    public void setBookedComputer(int bookedComputer) {
        if (bookedComputer < 0 || bookedComputer > totalComputer)
            System.out.println("Invalid booked computers");
        else
            this.bookedComputer = bookedComputer;
    }

    // Getters
    public int getTotalComputer() { return totalComputer; }
    public int getBookedComputer() { return bookedComputer; }
    public String getId() { return id; }
    public static int getTotalLabObjects() { return counter; }

    // BUSINESS METHODS
    public void bookComputers(int count) {
        if (count <= 0) {
            System.out.println("Invalid booking count");
        }
        else if (bookedComputer + count > totalComputer) {
            System.out.println("Not enough computers available!");
        }
        else {
            bookedComputer += count;
        }
    }

    public void cancelBooking(int count) {
        if (count <= 0) {
            System.out.println("Invalid cancel count");
        }
        else if (count > bookedComputer) {
            System.out.println("Cannot cancel more than booked!");
        }
        else {
            bookedComputer -= count;
        }
    }

    public int availableComputers() {
        return totalComputer - bookedComputer;
    }

    // equals()
    public boolean equals(Lab other) {
        return this.universityName.equals(other.universityName) &&
               this.departmentName.equals(other.departmentName) &&
               this.sectionName.equals(other.sectionName) &&
               this.labName.equals(other.labName) &&
               this.labDate.equals(other.labDate);
    }

    // toString()
    public String toString() {
        return "\nLab ID: " + id + "\nUniversity: " + universityName + "\nDepartment: " + departmentName +"\nSection: " + sectionName +
               "\nLab Name: " + labName +"\nTotal Computers: " + totalComputer + "\nBooked Computers: " + bookedComputer +
               "\nAvailable: " + availableComputers() +
               "\nScheduled Date: " + labDate +
               "\n-------------------------";
    }














}