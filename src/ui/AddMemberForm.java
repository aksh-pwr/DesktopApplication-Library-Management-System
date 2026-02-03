package ui;

import model.Member;
import service.LibraryService;

import javax.swing.*;
import java.awt.*;

public class AddMemberForm extends JFrame {

    private JTextField nameField, emailField, phoneField;
    private LibraryService service = new LibraryService();

    public AddMemberForm() {

        setTitle("Add Member");
        setSize(400, 300);
        setLayout(new GridLayout(4, 2));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        JButton addButton = new JButton("Add Member");
        add(addButton);

        addButton.addActionListener(e -> addMember());
    }

    private void addMember() {

        Member member = new Member(
                nameField.getText(),
                emailField.getText(),
                phoneField.getText()
        );

        boolean success = service.addMember(member);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Member added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            clearFields();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add member. Check input or database.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }
}
