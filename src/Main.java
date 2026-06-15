import ui.AccountOpeningForm;
import database.DatabaseConnection;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  FIRST BANK UGANDA - Account System");
        System.out.println("========================================");
        System.out.println("Testing database connection...");
        
        boolean dbReady = DatabaseConnection.testConnection();
        
        if (dbReady) {
            System.out.println("Database is ready!");
        } else {
            System.out.println("WARNING: Database not available!");
            System.out.println("Application will run but data won't be saved.");
        }
        
        System.out.println("Launching application...");
        
        SwingUtilities.invokeLater(() -> {
            new AccountOpeningForm();
        });
    }
}