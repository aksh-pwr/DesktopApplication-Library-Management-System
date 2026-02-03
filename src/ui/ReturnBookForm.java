package ui;

import service.LibraryService;

import javax.swing.*;
import java.awt.*;

public class ReturnBookForm extends JFrame {

    private JTextField bookIdField;
    private JTextField memberIdField;

    private LibraryService service = new LibraryService();

    public ReturnBookForm() {

        setTitle("Return Book");
        setSize(350, 200);
        setLayout(new GridLayout(3, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new JLabel("Book ID:"));
        bookIdField = new JTextField();
        add(bookIdField);

        add(new JLabel("Member ID:"));
        memberIdField = new JTextField();
        add(memberIdField);

        JButton returnBtn = new JButton("Return Book");
        add(returnBtn);

        returnBtn.addActionListener(e -> returnBook());
    }

    private void returnBook() {

        try {
            int bookId = Integer.parseInt(bookIdField.getText().trim());
            int memberId = Integer.parseInt(memberIdField.getText().trim());

            boolean success = service.returnBook(bookId, memberId);

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "Book returned successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                clearFields();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No active borrow record found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Book ID and Member ID must be numbers",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {
        bookIdField.setText("");
        memberIdField.setText("");
    }
}
