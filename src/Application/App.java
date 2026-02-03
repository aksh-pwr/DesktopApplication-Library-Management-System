package Application;

import javax.swing.SwingUtilities;
import ui.LibraryManagementApp;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LibraryManagementApp().setVisible(true);
        });
    }
}
