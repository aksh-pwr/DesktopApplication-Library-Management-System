package ui;

import service.LibraryService;

import javax.swing.*;
import java.awt.*;

public class IssueBookForm extends JFrame {

    private JTextField bookIdField;
    private JTextField memberIdField;

    private LibraryService service = new LibraryService();

    public IssueBookForm() {

        setTitle("Issue Book");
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

        JButton issueBtn = new JButton("Issue Book");
        add(issueBtn);

        issueBtn.addActionListener(e -> issueBook());
    }

    private void issueBook() {

        try {
            int bookId = Integer.parseInt(bookIdField.getText().trim());
            int memberId = Integer.parseInt(memberIdField.getText().trim());

            boolean success = service.issueBook(bookId, memberId);

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "Book issued successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                clearFields();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to issue book. Check IDs or availability.",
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
