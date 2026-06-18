package dao;
import model.Account;
import model.Transaction;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AccountDAO {
    public void createAccount(Account account){
        int rowsAffected = 0;
        try {
           Connection con = DBConnection.getConnection();
           String query = "INSERT INTO accounts(account_no, full_name, email, mobile, password, balance, account_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
           PreparedStatement ps = con.prepareStatement(query);
           ps.setLong(1, account.getAccountNo());
           ps.setString(2, account.getFullName());
           ps.setString(3, account.getEmail());
           ps.setString(4, account.getMobileNo());
           ps.setString(5, account.getPassword());
           ps.setDouble(6, account.getBalance());
           ps.setString(7, account.getAccountStatus());
         
           rowsAffected = ps.executeUpdate();
        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        if(rowsAffected > 0){
            System.out.println("Account created successfully.");
        }
    }

    public boolean login(long accountNo, String password){
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM accounts WHERE account_no = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setLong(1, accountNo);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return true;
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    public double getBalance(long accountNo){
        try {
          Connection con = DBConnection.getConnection();
          String query = "SELECT balance FROM accounts WHERE account_no = ?";
          PreparedStatement ps = con.prepareStatement(query);
          ps.setLong(1, accountNo);
          ResultSet rs = ps.executeQuery();
          if(rs.next()){
            return rs.getDouble("balance");
          }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return 0.0;
    }
    public boolean updateBalance(long accountNo, double newBalance){
        try{
            Connection con = DBConnection.getConnection();
            String query = "UPDATE accounts SET balance = ? WHERE account_no = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, newBalance);
            ps.setLong(2, accountNo);
            int rowAffected = ps.executeUpdate();
            if(rowAffected > 0){
                return true;
            }

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    
    public boolean accountExists(long accountNo){
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM accounts WHERE account_no = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setLong(1, accountNo);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return true;
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    
    public ArrayList<Transaction> getTransactionHistory(long accountNo){
        ArrayList<Transaction> history = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM transactions WHERE account_no = ? ORDER BY txn_date DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setLong(1, accountNo);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Transaction t = new Transaction();
                t.setAccountNo(rs.getLong("account_no"));
                t.setTxnType(rs.getString("txn_type"));
                t.setAmount(rs.getDouble("amount"));
                t.setTxnDate(rs.getTimestamp("txn_date"));

                history.add(t);
            }
        }   
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return history;
    }

    public ArrayList<Transaction> getTransaction(long accountNo, int days){
        ArrayList<Transaction> history = new ArrayList<>();
        try {
           Connection con = DBConnection.getConnection();
           String query = "SELECT * FROM transactions WHERE account_no = ? AND txn_date >=NOW() - INTERVAL ? DAY ORDER BY txn_date DESC";
           PreparedStatement ps = con.prepareStatement(query);
           ps.setLong(1, accountNo);
           ps.setInt(2, days);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               Transaction t = new Transaction();
               t.setAccountNo(rs.getLong("account_no"));
               t.setTxnType(rs.getString("txn_type"));
               t.setAmount(rs.getDouble("amount"));
               t.setTxnDate(rs.getTimestamp("txn_date"));

               history.add(t);
           }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return history;
    }
    public boolean addTransaction(long accountNo, String txnType, double amount, String description){
        int rowsaffected = 0;
        try {
           Connection con = DBConnection.getConnection();
           String query = "INSERT INTO transactions(account_no, txn_type, amount, description) VALUES(?, ?, ?, ?)";
           PreparedStatement ps = con.prepareStatement(query);
           ps.setLong(1, accountNo);
           ps.setString(2, txnType);
           ps.setDouble(3, amount);
           ps.setString(4, description);
           rowsaffected = ps.executeUpdate();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        if(rowsaffected > 0){
           return true;
        }
        return false;
    }

    public boolean changePassword(long accountNo, String oldPassword, String newPassword){
        int rowsaffected = 0;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM accounts WHERE account_no = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setLong(1, accountNo);
            ps.setString(2, oldPassword);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                String query1 = "UPDATE accounts SET password = ? WHERE account_no = ?";
                PreparedStatement ps1 = con.prepareStatement(query1);
                ps1.setString(1, newPassword);
                ps1.setLong(2, accountNo);
                rowsaffected = ps1.executeUpdate();
            }

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        if(rowsaffected >0){
            return true;
        }
        return false;
    }
    public boolean verifyPassword(long accountNo, String oldPassword){
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM accounts WHERE account_no = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setLong(1, accountNo);
            ps.setString(2, oldPassword);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return true;
            }

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    
}