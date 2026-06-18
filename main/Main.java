package main;

import java.sql.Connection;
import util.DBConnection;
import java.util.Scanner;
import model.Account;
import dao.AccountDAO;
import dao.AdminDAO;
import java.util.ArrayList;
import model.Transaction;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if(con != null) {

            System.out.println(  "Database Connected Successfully");

        } else {

            System.out.println("Connection Failed");
        }
        while(true) {
           Scanner sc = new Scanner(System.in);
           System.out.println("====== BANKING SYSTEM ====== ");
           System.out.println("1. Create Account");
           System.out.println("2. User Login");
           System.out.println("3. Admin Login");
           System.out.println("4. Exit");
        
           System.out.println("Enter your choice: ");
           int choice = sc.nextInt();
           sc.nextLine();
            switch(choice) {
                case 1:
                   System.out.println("Enter Account Number: ");
                   long accountNo = sc.nextLong();
                   sc.nextLine();
                   System.out.println("Enter Full Name: ");
                   String fullName = sc.nextLine();
                   System.out.println("Enter Email: ");
                   String email = sc.nextLine();
                   System.out.println("Enter Mobile Number: ");
                   String mobileNo = sc.nextLine();
                   System.out.println("Enter Password: ");
                   String password = sc.nextLine();
                   double balance = 0.0;
                   String accountStatus = "ACTIVE";       
                   Account acc = new Account(accountNo,
                       fullName,
                       email,
                       mobileNo,
                       password,
                       balance,
                       accountStatus);
                   AccountDAO accountDAO = new AccountDAO();
                   accountDAO.createAccount(acc);
                   break;
                case 2:
                   AdminDAO admnDAO = new AdminDAO();
                   System.out.println("Enter Account Number: ");
                   accountNo = sc.nextLong();
                   sc.nextLine();
                   Account st = admnDAO.searchAccount(accountNo);
                   if(st.getAccountStatus().equals("DELETED")){
                   System.out.println("This account is deleted");
                   break;
                   }
                   System.out.println("Enter password: ");
                   password = sc.nextLine();
                   AccountDAO loginDAO = new AccountDAO();
                   boolean isLogin = loginDAO.login(accountNo, password);
                
                  if(isLogin){
                     System.out.println("Login Successful");
                     boolean userLoggedIn = true;
                     while(userLoggedIn){
                        System.out.println("====== User menu ======");
                        System.out.println("1. Check Balance");
                        System.out.println("2. Deposit Money");
                        System.out.println("3. Withdraw Money");
                        System.out.println("4. Transfer Money");
                        System.out.println("5. Transaction History");
                        System.out.println("6. Change password");
                        System.out.println("7. Logout");
                        System.out.println("Enter your choice: ");
                        int userChoice = sc.nextInt();
                        sc.nextLine();
                        switch(userChoice){
                            case 1:
                                double Current_balance = loginDAO.getBalance(accountNo);
                                System.out.println("Your current balance is: "+Current_balance);

                                break;
                            case 2:
                                Account status1 = admnDAO.searchAccount(accountNo);
                                if(status1.getAccountStatus().equals("FROZEN")){
                                    System.out.println("This account has been frozen");
                                    break;
                                }
                                System.out.println("Enter amount to deposit:");
                                double depositAmount = sc.nextDouble();
                                if (depositAmount <= 0) {
                                    System.out.println("Invalid deposit amount: ");
                                    break;
                                }
                                double currentBalance = loginDAO.getBalance(accountNo);
                                currentBalance = currentBalance + depositAmount;
                                boolean isUpdated = loginDAO.updateBalance(accountNo, currentBalance);
                                if(isUpdated){
                                    loginDAO.addTransaction(accountNo, "Deposit", depositAmount, "Cash Deposit");
                                    System.out.println("Deposit successful");
                                    System.out.println("Your new Balance is: "+currentBalance);
                                }
                                else{
                                    System.out.println("Deposit failed");
                                }

                                break;
                            case 3:
                                Account status2 = admnDAO.searchAccount(accountNo);
                                if(status2.getAccountStatus().equals("FROZEN")){
                                    System.out.println("this account has frozen");
                                    break;
                                }
                                System.out.println("Enter amount to withdraw:");
                                double withdrawAmount = sc.nextDouble();
                                double currentBalance1 = loginDAO.getBalance(accountNo);
                                if(withdrawAmount <=0 || withdrawAmount > currentBalance1){
                                    System.out.println("Invalid withdraw amount");
                                    break;
                                }
                                currentBalance1 = currentBalance1 - withdrawAmount;
                                boolean isWithdrawn = loginDAO.updateBalance(accountNo, currentBalance1);
                                if(isWithdrawn){
                                    loginDAO.addTransaction(accountNo, "withdraw", withdrawAmount, "Cash withdrawal");
                                    System.out.println("Withdraw successful");
                                    System.out.println("Your remaining Balance is: "+currentBalance1);
                                }
                                else{
                                    System.out.println("Withdraw failed");
                                }
                                break;
                            case 4:
                                Account stts = admnDAO.searchAccount(accountNo);
                                if(stts.getAccountStatus().equals("FROZEN")){
                                    System.out.println("This account is frozen");
                                    break;
                                }
                                System.out.println("Enter recipient account number: ");
                                long recipientAccountNo = sc.nextLong();
                                Account stts1 = admnDAO.searchAccount(recipientAccountNo);
                                if(stts1.getAccountStatus().equals("FROZEN")){
                                    System.out.println("Recipient account is frozen");
                                    System.out.println("Money can not be transfered to this account");
                                    break;
                                }
                                if(stts1.getAccountStatus().equals("DELETED")){
                                    System.out.println("Recipient account is deleted");
                                    System.out.println("Money can not be transfered to this account");
                                    break;
                                }
                                boolean isRecipientExist = loginDAO.accountExists(recipientAccountNo);
                                if(!isRecipientExist){
                                    System.out.println("Recipient account does not exist");
                                    break;
                                }
                                if(recipientAccountNo == accountNo){
                                    System.out.println("You cannot transfer to your own account");
                                    break;
                                }
                                System.out.println("Enter amount to transfer: ");
                                double transferAmount = sc.nextDouble();
                                double SenderCurrentBalance = loginDAO.getBalance(accountNo);
                                if(SenderCurrentBalance < transferAmount || transferAmount <= 0){
                                    System.out.println("Invalid transfer amount");
                                    break;
                                }
                                SenderCurrentBalance = SenderCurrentBalance - transferAmount;
                                boolean isSenderUpdated = loginDAO.updateBalance(accountNo, SenderCurrentBalance);
                                if(isSenderUpdated){
                                    double recipientCurrentBalance = loginDAO.getBalance(recipientAccountNo);
                                    recipientCurrentBalance = recipientCurrentBalance + transferAmount;
                                    boolean isRecipientUpdated = loginDAO.updateBalance(recipientAccountNo, recipientCurrentBalance);
                                    if(isRecipientUpdated){
                                        loginDAO.addTransaction(accountNo, "Transfer out", transferAmount, "Transferred to" +recipientAccountNo);
                                        loginDAO.addTransaction(recipientAccountNo, "Transfer In", transferAmount, "Received from "+ accountNo);
                                        System.out.println("Transfer successful");
                                        System.out.println("Your currnet balance is: "+SenderCurrentBalance);
                                    }
                                    else{
                                        System.out.println("Transfer failed, rolling back sender's balance");
                                        loginDAO.updateBalance(accountNo, SenderCurrentBalance + transferAmount); 
                                    }
                                }
                                else{
                                    System.out.println("Transfer failed");
                                }
                                break;
                            case 5:
                                System.out.println("====== Transaction History ======");
                                System.out.println("1. last 1 day");
                                System.out.println("2. Last 7 days");
                                System.out.println("3. Last 30 days");
                                System.out.println("4. All transaction");
                                System.out.println("Enter your choice: ");
                                int historyChoice = sc.nextInt();
                                switch(historyChoice){
                                    case 1:
                                         ArrayList<Transaction> history1 = loginDAO.getTransaction(accountNo,1);
                                         for(Transaction t : history1){
                                         System.out.println("---------");
                                         System.out.println("Type : "+t.getTxnType());
                                         System.out.println("Amount : "+t.getAmount());
                                         System.out.println("Date : "+t.getTxnDate());
                                        } 
                                        break;
                                    case 2:
                                        ArrayList<Transaction> history2 = loginDAO.getTransaction(accountNo,7);
                                         for(Transaction t : history2){
                                         System.out.println("---------");
                                         System.out.println("Type : "+t.getTxnType());
                                         System.out.println("Amount : "+t.getAmount());
                                         System.out.println("Date : "+t.getTxnDate());
                                        } 
                                        break;
                                    case 3:
                                        ArrayList<Transaction> history3 = loginDAO.getTransaction(accountNo,30);
                                         for(Transaction t : history3){
                                         System.out.println("---------");
                                         System.out.println("Type : "+t.getTxnType());
                                         System.out.println("Amount : "+t.getAmount());
                                         System.out.println("Date : "+t.getTxnDate());
                                        } 
                                        break;
                                    case 4:
                                         ArrayList<Transaction> history4 = loginDAO.getTransactionHistory(accountNo);
                                         for(Transaction t : history4){
                                         System.out.println("---------");
                                         System.out.println("Type : "+t.getTxnType());
                                         System.out.println("Amount : "+t.getAmount());
                                         System.out.println("Date : "+t.getTxnDate());
                                        }
                                        break;
                                    default:
                                        System.out.println("Invalid choice");                
                                }
                                break;
                            case 6: 
                                System.out.println("Enter old password");
                                String oldPassword = sc.nextLine();
                                boolean isverify = loginDAO.verifyPassword(accountNo, oldPassword);
                                if(isverify){
                                    while(true){
                                        System.out.println("Enter new password");
                                        String newPassword = sc.nextLine();
                                        System.out.println("Re-enter new password");
                                        String cnfPassword = sc.nextLine();
                                        if(newPassword.equals(cnfPassword)){
                                            boolean isChange = loginDAO.changePassword(accountNo, oldPassword, newPassword);
                                            if(isChange){
                                                System.out.println("Password changed successfully");
                                            }
                                            else{
                                                System.out.println("Password change failed"); 
                                            }
                                            break;
                                        }
                                        else{
                                            System.out.println("Re-entered password doesn't match with new password");
                                            System.out.println("Enter the password again");
                                        }
                                    } 
                                }
                                else{
                                    System.out.println("Old password doesn't match");
                                    break;
                                }
                               
                                break;    
                            case 7:
                                System.out.println("Logout Successful");
                                userLoggedIn = false;
                                break;
                            default:
                                System.out.println("Invalid choice");
                        }
                     }
                  }
                  else{
                     System.out.println("Invalid credentials");
                  }
                  break;
                case 3:
                    System.out.println("Enter User Name: ");
                    String username = sc.nextLine();
                    
                    System.out.println("Enter password: ");
                    String password1 = sc.nextLine();  
                    System.out.println("Username: "+username);
                    System.out.println("Password: "+password1);
                    AdminDAO adminDAO = new AdminDAO();
                    AccountDAO acntDAO = new AccountDAO();
                    boolean isAdminLogin = adminDAO.adminLogin(username, password1);
                    if(isAdminLogin){
                       System.out.println("Admin login successful");
                       boolean adminLoggedIn = true;
                       while(adminLoggedIn){
                          System.out.println("1. View all accounts");
                          System.out.println("2. Search account");
                          System.out.println("3. Freeze account");
                          System.out.println("4. Activate account");
                          System.out.println("5. Delete account");
                          System.out.println("6. View total bank balance");
                          System.out.println("7. View all transactions");
                          System.out.println("8. Logout");
                          System.out.println("Enter your choice");
                          int adminChoice = sc.nextInt();
                          sc.nextLine();
                          switch(adminChoice){
                            
                            case 1:
                                ArrayList<Account> accounts = adminDAO.getAllAccounts();
                                for(Account a:accounts){
                                    System.out.println("------------------");
                                    System.out.println("Account number: " +a.getAccountNo());
                                    System.out.println("Full Name: "+a.getFullName());
                                    System.out.println("Email Id: "+a.getEmail());
                                    System.out.println("Mobile No: "+a.getMobileNo());
                                    System.out.println("Balance: "+a.getBalance());
                                    System.out.println("Account status: "+a.getAccountStatus());
                                }
                                break;
                            case 2:
                                System.out.println("Enter account number to be searched");
                                long searchAccountNo = sc.nextLong();
                                Account a = adminDAO.searchAccount(searchAccountNo);
                                if(a == null){
                                    System.out.println("Account not found");
                                }
                                else{
                                    System.out.println("Account number: "+a.getAccountNo());
                                    System.out.println("Full name: "+a.getFullName());
                                    System.out.println("Email Id: "+a.getEmail());
                                    System.out.println("Mobile No: "+a.getMobileNo());
                                    System.out.println("Balance: "+a.getBalance());
                                    System.out.println("Account status: "+a.getAccountStatus());
                                }
                                break;
                            case 3:
                                System.out.println("Enter the account number");
                                long frozenAccountNo = sc.nextLong();
                               
                                boolean isExist = acntDAO.accountExists(frozenAccountNo);
                                if(!isExist){
                                    System.out.println("Account number does not exist");
                                    break;
                                }
                                Account account = adminDAO.searchAccount(frozenAccountNo);
                                if(account.getAccountStatus().equals("FROZEN")){
                                    System.out.println("Account is already frozen");
                                    break;
                                }
                                boolean isFrozen = adminDAO.freezAccount(frozenAccountNo);
                                if(isFrozen){
                                    System.out.println("Account number "+frozenAccountNo+" has been frozen successfully");
                                }
                                else{
                                    System.out.println("Frozen process failed");
                                }
                                break;
                            case 4:
                                System.out.println("Enter the account number want to activate");
                                long activateAccountNo = sc.nextLong();
                                
                                boolean exist = acntDAO.accountExists(activateAccountNo); 
                                if(!exist){
                                    System.out.println("Account does not exist");
                                    break;
                                }
                                Account acnt = adminDAO.searchAccount(activateAccountNo);
                                if(acnt.getAccountStatus().equals("ACTIVE")){
                                    System.out.println("Account is already activated");
                                    break;
                                }
                                boolean isActivate = adminDAO.activateAccount(activateAccountNo);
                                if(isActivate){
                                    System.out.println("Account number "+activateAccountNo+" has been activated successfully");
                                }
                                else{
                                    System.out.println("Activation process has failed");
                                }
                                break;
                            case 5:
                                System.out.println("Enter the account number want to delete");
                                long dltAccountNo = sc.nextLong();
                                
                                boolean isCheck = acntDAO.accountExists(dltAccountNo);
                                if(!isCheck){
                                    System.out.println("Account does not exist");
                                    break;
                                }
                                Account acnot = adminDAO.searchAccount(dltAccountNo);
                                if(acnot.getAccountStatus().equals("DELETED")){
                                    System.out.println("Account is alrady deleted");
                                    break;
                                }
                                if(acnot.getBalance() != 0.0){
                                    System.out.println("Account can not be deleted. Balance is not zero");
                                    break;
                                }
                                boolean isDelete = adminDAO.deleteAccount(dltAccountNo);
                                if(isDelete){
                                    System.out.println("Account is deleted successfully");
                                }
                                else{
                                    System.out.println("Account deletion has failed");
                                }
                                break;
                            case 6:
                                double totalBalance = adminDAO.getTotalBalance();
                                System.out.println("Total bank balance: "+totalBalance);
                                break;
                            case 7:
                                ArrayList<Transaction> Transactions = adminDAO.getAllTransactions();
                                if(Transactions.isEmpty()){
                                    System.out.println("No transaction found");
                                    break;
                                }
                                for(Transaction t : Transactions){
                                    System.out.println("-----------");
                                    System.out.println("AccountNo: "+t.getAccountNo());
                                    System.out.println("Type: "+t.getTxnType());
                                    System.out.println("Amount: "+t.getAmount());
                                    System.out.println("Description: "+t.getDescription());
                                    System.out.println("Date: "+t.getTxnDate());
                                    
                                }
                               break;
                            case 8:
                                System.out.println("Logout successful");
                                adminLoggedIn = false;
                                break;
                            default:
                                System.out.println("Invalid choice");
                                break;                                
                          }
                       }
                    }
                    else{
                        System.out.println("Invalid credentials");
                    }
                    break;
                case 4:
                   System.out.println("Thank You for using Banking System");
                   return;
                default:
                   System.out.println("Invalid Choice");
            }                    
        }    
    }
}