package Java_project;

import java.sql.*;
import java.util.Scanner;

public class AdminPanel {

    // Method to show all empty beds
    public void showAvailableBeds() {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            stmt = con.createStatement();
            String query = "SELECT * FROM beds WHERE status = 'AVAILABLE'";
            rs = stmt.executeQuery(query);

            System.out.println("\n--- AVAILABLE BEDS LIST ---");
            System.out.printf("%-10s %-15s %-10s\n", "Bed ID", "Room Number", "Price");
            System.out.println("-------------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-10d %-15d %-10.2f\n", 
                    rs.getInt("bed_id"), 
                    rs.getInt("room_number"), 
                    rs.getDouble("price"));
            }

            if (!found) System.out.println("No beds available currently.");
            System.out.println("-------------------------------------");

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if(con != null) con.close(); } catch (SQLException e) {}
        }
    }

    // --- MAIN RUNNER ---
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BedBookingService studentService = new BedBookingService();
        AdminPanel adminService = new AdminPanel();

        while(true) {
            System.out.println("\n=== FIND YOUR BED: MAIN MENU ===");
            System.out.println("1. Admin: View Available Beds");
            System.out.println("2. Student: Book a Bed");
            System.out.println("3. Exit");
            System.out.print("Select Option: ");
            
            int choice = sc.nextInt();

            switch(choice) {
                case 1:
                    adminService.showAvailableBeds();
                    break;
                case 2:
                    studentService.bookBed();
                    break;
                case 3:
                    System.out.println("Exiting System. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Option.");
            }
        }
    }
}