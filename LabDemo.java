public class LabDemo {
    public static void main(String[] args) {

        Lab l1 = new Lab();
        Lab l2 = new Lab("COMSATS");
        Lab l3 = new Lab("COMSATS", "CS");
        Lab l4 = new Lab("COMSATS", "CS", "BCS-C");
        
        Date d = new Date(9, 3, 2026);
        Lab l5 = new Lab("COMSATS", "CS", "BCS-C", "Programming Lab", 50, 10, d);

        // Copy Constructor
        Lab l6 = new Lab(l5);

        // Booking or Cancel operations
        l5.bookComputers(5);
        l5.cancelBooking(3);

        // Compare objects
        System.out.println("Are l5 and l6 equal? " + l5.equals(l6));

        // Print all labs
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        System.out.println(l4);
        System.out.println(l5);
        System.out.println(l6);

        // Total lab objects
        System.out.println("Total Lab Objects: " + Lab.getTotalLabObjects());
    }
}