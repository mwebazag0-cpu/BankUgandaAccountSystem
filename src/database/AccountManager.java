package database;

import java.sql.*;

public class AccountManager {
    
    public static boolean saveAccount(
            String accountNumber,
            String firstName,
            String lastName,
            String nin,
            String email,
            String phone,
            String pin,
            String birthDate,
            String accountType,
            String branch,
            double openingDeposit,
            String secondNin) {
        
        String sql = "INSERT INTO accounts (account_number, first_name, last_name, nin, " +
                     "email, phone, pin_hash, birth_date, account_type, branch, " +
                     "opening_deposit, second_nin) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, firstName);
            pstmt.setString(3, lastName);
            pstmt.setString(4, nin);
            pstmt.setString(5, email);
            pstmt.setString(6, phone);
            pstmt.setString(7, hashPIN(pin));
            pstmt.setString(8, birthDate);
            pstmt.setString(9, accountType);
            pstmt.setString(10, branch);
            pstmt.setDouble(11, openingDeposit);
            pstmt.setString(12, secondNin);
            
            int rows = pstmt.executeUpdate();
            System.out.println("Account saved to database. Rows affected: " + rows);
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error saving account: " + e.getMessage());
            return false;
        }
    }
    
    public static String getNextAccountNumber(String branchCode) throws SQLException {
        int year = java.time.Year.now().getValue();
        
        String selectSql = "SELECT counter FROM account_counter WHERE branch_code = ? AND year = ?";
        String updateSql = "UPDATE account_counter SET counter = counter + 1 WHERE branch_code = ? AND year = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            try (PreparedStatement selectStmt = conn.prepareStatement(selectSql);
                 PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                
                selectStmt.setString(1, branchCode);
                selectStmt.setInt(2, year);
                
                ResultSet rs = selectStmt.executeQuery();
                int counter = 1;
                
                if (rs.next()) {
                    counter = rs.getInt("counter");
                }
                
                updateStmt.setString(1, branchCode);
                updateStmt.setInt(2, year);
                updateStmt.executeUpdate();
                
                conn.commit();
                
                String sequential = String.format("%06d", counter);
                return branchCode + "-" + year + "-" + sequential;
                
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
    
    public static int getTotalAccounts() {
        String sql = "SELECT COUNT(*) FROM accounts";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error counting accounts: " + e.getMessage());
        }
        return 0;
    }
    
    private static String hashPIN(String pin) {
        return Integer.toHexString(pin.hashCode());
    }
}