package com.lms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.lms.util.DBConnection;

public class IssueDAO {

    // ISSUE BOOK WITH TRANSACTION
    public void issueBook(int bookId, int memberId) {

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // TRANSACTION START

            // 1. Check book quantity
            String checkQty = "SELECT quantity FROM books WHERE book_id = ?";
            PreparedStatement ps1 = con.prepareStatement(checkQty);
            ps1.setInt(1, bookId);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next() || rs.getInt("quantity") <= 0) {
                System.out.println(" Book not available");
                con.rollback();
                return;
            }

            // 2. Insert issue record
            String issueSql = """
                INSERT INTO issued_books(book_id, member_id, issue_date, status)
                VALUES (?, ?, CURDATE(), 'ISSUED')
                """;

            PreparedStatement ps2 = con.prepareStatement(issueSql);
            ps2.setInt(1, bookId);
            ps2.setInt(2, memberId);
            ps2.executeUpdate();

            // 3. Decrease book quantity
            String updateQty = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";
            PreparedStatement ps3 = con.prepareStatement(updateQty);
            ps3.setInt(1, bookId);
            ps3.executeUpdate();

            con.commit(); //  SUCCESS
            System.out.println(" Book issued successfully");

        } catch (Exception e) {
            try {
                if (con != null) con.rollback(); //  ROLLBACK
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }

    // RETURN BOOK + FINE
    public void returnBook(int issueId) {

        Connection con = null;
        final int FINE_PER_DAY = 5; // ₹5 per day

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); //  TRANSACTION START

            // 1. Get issue details
            String fetchIssue = """
                SELECT book_id, issue_date 
                FROM issued_books 
                WHERE issue_id = ? AND status = 'ISSUED'
                """;

            PreparedStatement ps1 = con.prepareStatement(fetchIssue);
            ps1.setInt(1, issueId);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                System.out.println(" Invalid issue ID");
                con.rollback();
                return;
            }

            int bookId = rs.getInt("book_id");
            Date issueDate = rs.getDate("issue_date");

            // 2. Calculate fine
            long daysLate =
                    (System.currentTimeMillis() - issueDate.getTime())
                            / (1000 * 60 * 60 * 24);

            int fine = (daysLate > 7) ? (int) (daysLate - 7) * FINE_PER_DAY : 0;

            // 3. Update issue record
            String returnSql = """
                UPDATE issued_books
                SET return_date = CURDATE(), status = 'RETURNED'
                WHERE issue_id = ?
                """;

            PreparedStatement ps2 = con.prepareStatement(returnSql);
            ps2.setInt(1, issueId);
            ps2.executeUpdate();

            // 4. Increase book quantity
            String updateQty = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
            PreparedStatement ps3 = con.prepareStatement(updateQty);
            ps3.setInt(1, bookId);
            ps3.executeUpdate();

            con.commit(); //  SUCCESS

            System.out.println("Book returned successfully");
            System.out.println(" Fine amount: ₹" + fine);

        } catch (Exception e) {
            try {
                if (con != null) con.rollback(); // ROLLBACK
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }
}
