package dao;

import db.DatabaseConnection;
import model.BorrowRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BorrowDAO {

    // ISSUE BOOK (already done)
	public boolean issueBook(BorrowRecord record) {

	    String sql = """
	        INSERT INTO borrow_records
	        (book_id, member_id, issue_date, due_date)
	        VALUES (?, ?, ?, ?)
	    """;

	    Connection con = null;
	    PreparedStatement ps = null;

	    try {
	        con = DatabaseConnection.getInstance().getConnection();

	        if (con == null) {
	            System.out.println("DB connection is null");
	            return false;
	        }

	        ps = con.prepareStatement(sql);

	        ps.setInt(1, record.getBookId());
	        ps.setInt(2, record.getMemberId());
	        ps.setDate(3, java.sql.Date.valueOf(record.getIssueDate()));
	        ps.setDate(4, java.sql.Date.valueOf(record.getDueDate()));

	        int rows = ps.executeUpdate();
	        return rows > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    } finally {
	        try {
	            if (ps != null) ps.close();
	            // ❌ DO NOT CLOSE CONNECTION HERE
	        } catch (Exception ignored) {}
	    }
	}


    // ✅ RETURN BOOK
    public boolean returnBook(int bookId, int memberId) {

        String sql = """
            UPDATE borrow_records
            SET return_date = CURRENT_DATE
            WHERE book_id = ? AND member_id = ?
              AND return_date IS NULL
        """;

        try (Connection con = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, memberId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
