package dao;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Transaction;

import model.Account;

public class AdminDAO {
    public boolean adminLogin(String username, String password){
        try {
          Connection con = DBConnection.getConnection();
          String query = "SELECT * FROM admins WHERE username = ? AND password = ?";
          PreparedStatement ps = con.prepareStatement(query);
          ps.setString(1, username);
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

    public ArrayList<Account>getAllAccounts(){
        ArrayList<Account> accounts = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM accounts";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Account a = new Account();
                a.setAccountNo(rs.getLong("account_no"));
                a.setFullName(rs.getString("full_name"));
                a.setEmail(rs.getString("email"));
                a.setMobileNo(rs.getString("mobile"));
                a.setBalance(rs.getDouble("balance"));
                a.setAccountStatus(rs.getString("account_status"));
                accounts.add(a);
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        return accounts;
    }

    public Account searchAccount(long accountNo){
      try {
        Connection con = DBConnection.getConnection();
        String query = "SELECT * FROM accounts WHERE account_no = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setLong(1, accountNo);
        ResultSet rs = ps.executeQuery();
        if(rs.next()){
          Account a = new Account();
          a.setAccountNo(rs.getLong("account_no"));
          a.setFullName(rs.getString("full_name"));
          a.setEmail(rs.getString("email"));
          a.setMobileNo(rs.getString("mobile"));
          a.setBalance(rs.getDouble("balance"));
          a.setAccountStatus(rs.getString("account_status"));
          return a;
        }
      }
      catch(Exception e){
        System.out.println(e.getMessage());
      }
      return null;
    }
    public boolean freezAccount(long accountNo){
      int rowAffected = 0;
      try {
        Connection con = DBConnection.getConnection();
        String query = "UPDATE accounts SET account_status = 'FROZEN' WHERE account_no = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setLong(1, accountNo);
        rowAffected = ps.executeUpdate();
        if(rowAffected > 0){
          return true;
        }
      }
      catch(Exception e){
        System.out.println(e.getMessage());
      }
      return false;
    }

    public boolean activateAccount(long accountNo){
      int rowAffected = 0;
      try {
        Connection con = DBConnection.getConnection();
        String query = "UPDATE accounts SET account_status = 'ACTIVE' WHERE account_no = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setLong(1, accountNo);
        rowAffected = ps.executeUpdate();
        if(rowAffected > 0){
          return true;
        }
      }
      catch(Exception e){
        System.out.println(e.getMessage());
      }
      return false;
    }

    public boolean deleteAccount(long accountNo){
      int rowAffected = 0;
      try {
        Connection con = DBConnection.getConnection();
        String query = "UPDATE accounts SET account_status = 'DELETED' WHERE account_no = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setLong(1, accountNo);
        rowAffected = ps.executeUpdate();
        if(rowAffected > 0){
          return true;
        }
      }
      catch(Exception e){
        System.out.println(e.getMessage());
      }
      return false;
    }

    public double getTotalBalance(){
      try {
        Connection con = DBConnection.getConnection();
        String query = "SELECT SUM(balance) AS total_balance FROM accounts";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();
        if(rs.next()){
          return rs.getDouble("total_balance");
        }
      }
      catch(Exception e){
        System.out.println(e.getMessage());
      }
      return 0.0;
    }
    public ArrayList<Transaction> getAllTransactions(){
      ArrayList<Transaction> history = new ArrayList<>();
      try {
        Connection con = DBConnection.getConnection();
        String query = "SELECT * FROM transactions ORDER BY txn_date DESC";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();
        while(rs.next()){
          Transaction t = new Transaction();
          t.setAccountNo(rs.getLong("account_no"));
          t.setTxnType(rs.getString("txn_type"));
          t.setAmount(rs.getDouble("amount"));
          t.setDescription(rs.getString("description"));
          t.setTxnDate(rs.getTimestamp("txn_date"));

          history.add(t);
        }
      }
      catch(Exception e){
        System.out.println(e.getMessage());
      }
      return history;
    }
}
