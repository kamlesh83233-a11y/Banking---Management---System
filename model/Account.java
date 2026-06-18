package model;

public class Account {
    private long accountNo;
    private String fullName;
    private String email;
    private String mobileNo;
    private String password;
    private double balance;
    private String accountStatus;

    public Account(){
        
    }
    public Account(long accountNo, String fullName, String email, String mobileNo, String password, double balance, String accountStatus){
        this.accountNo = accountNo;
        this.fullName = fullName;
        this.email = email;
        this.mobileNo = mobileNo;
        this.password = password;
        this.balance = balance;
        this.accountStatus = accountStatus;
    }
    public void setAccountNo(long accountNo){
        this.accountNo = accountNo;
    }
    public long getAccountNo(){
        return accountNo;
    }
    public void setFullName(String fullName){
        this.fullName = fullName;
    }
    public String getFullName(){
        return fullName;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return email;
    }
    public void setMobileNo(String mobileNo){
        this.mobileNo = mobileNo;
    }
    public String getMobileNo(){
        return mobileNo;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public String getPassword(){
        return password;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public double getBalance(){
        return balance;
    }
    public void setAccountStatus(String accountStatus){
        this.accountStatus = accountStatus;
    }
    public String getAccountStatus(){
        return accountStatus;
    }

}