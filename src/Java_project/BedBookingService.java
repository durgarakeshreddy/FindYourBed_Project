package Java_project;
import java.sql.*;
import java.util.Scanner;

public class BedBookingService {

    public void bookBed() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- STUDENT BOOKING PORTAL ---");
        System.out.print("Enter Your Name: ");
        String studentName = sc.next();
        
        System.out.print("Enter Bed ID you want to book: ");
        int bedId = sc.nextInt();

        Connection con = null;
        PreparedStatement checkStmt = null;
        PreparedStatement updateStmt = null;
        PreparedStatement bookStmt = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            
            // A. Check if bed exists and is available
            String checkQuery = "SELECT status FROM beds WHERE bed_id = ?";
            checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, bedId);
            rs = checkStmt.executeQuery();

            if (rs.next()) {
                String status = rs.getString("status");
                if ("BOOKED".equalsIgnoreCase(status)) {
                    System.out.println("❌ Sorry! Bed ID " + bedId + " is already BOOKED.");
                    return; 
                }
            } else {
                System.out.println("❌ Invalid Bed ID! This bed does not exist.");
                return;
            }

            // B. If Available -> Book it
            // 1. Update Bed Status
            String updateQuery = "UPDATE beds SET status = 'BOOKED' WHERE bed_id = ?";
            updateStmt = con.prepareStatement(updateQuery);
            updateStmt.setInt(1, bedId);
            updateStmt.executeUpdate();

            // 2. Add to Booking History
            String insertQuery = "INSERT INTO bookings (student_name, bed_id, booking_date) VALUES (?, ?, NOW())";
            bookStmt = con.prepareStatement(insertQuery);
            bookStmt.setString(1, studentName);
            bookStmt.setInt(2, bedId);
            bookStmt.executeUpdate();

            System.out.println("✅ CONGRATULATIONS! Bed " + bedId + " is successfully booked for " + studentName);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Close resources to prevent leaks
            try { if(con != null) con.close(); } catch (SQLException e) {}
        }
    }
}
