package service;

import dao.BookDAO;
import dao.BorrowDAO;
import dao.MemberDAO;
import model.Book;
import model.BorrowRecord;
import model.Member;

public class LibraryService {

    private BookDAO bookDAO = new BookDAO();
    private MemberDAO memberDAO = new MemberDAO();
    private BorrowDAO borrowDAO = new BorrowDAO();

    // ✅ Add Book
    public boolean addBook(Book book) {

        if (book == null) return false;

        if (book.getQuantity() <= 0) {
            System.out.println("Invalid book quantity");
            return false;
        }

        if (book.getAvailable() > book.getQuantity()) {
            book.setAvailable(book.getQuantity());
        }

        return bookDAO.addBook(book);
    }

    // ✅ Add Member
    public boolean addMember(Member member) {

        if (member == null) return false;

        if (member.getName() == null || member.getName().trim().isEmpty()) {
            System.out.println("Member name is empty");
            return false;
        }

        if (member.getEmail() == null || member.getEmail().trim().isEmpty()) {
            System.out.println("Member email is empty");
            return false;
        }

        return memberDAO.addMember(member);
    }

    // ✅ Issue Book
    public boolean issueBook(int bookId, int memberId) {

        if (bookId <= 0 || memberId <= 0) {
            System.out.println("Invalid book/member ID");
            return false;
        }

        BorrowRecord record = new BorrowRecord(bookId, memberId);
        return borrowDAO.issueBook(record);
    }
    
 // ✅ Return Book
    public boolean returnBook(int bookId, int memberId) {

        if (bookId <= 0 || memberId <= 0) {
            System.out.println("Invalid book/member ID");
            return false;
        }

        return borrowDAO.returnBook(bookId, memberId);
    }

}
