package ui;

import javax.swing.*;
import java.awt.*;

public class LibraryManagementApp extends JFrame {

    public LibraryManagementApp() {

        setTitle("Library Management System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ✅ Use layout manager (NOT null)
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 40));

        JButton addMemberBtn = new JButton("Add Member");
        JButton issueBookBtn = new JButton("Issue Book");

        add(addMemberBtn);
        add(issueBookBtn);

        addMemberBtn.addActionListener(e -> {
            new AddMemberForm().setVisible(true);
        });

        issueBookBtn.addActionListener(e -> {
            new IssueBookForm().setVisible(true);
        });
        
        JButton returnBookBtn = new JButton("Return Book");
        add(returnBookBtn);

        returnBookBtn.addActionListener(e -> {
            new ReturnBookForm().setVisible(true);
        });

    }
}
