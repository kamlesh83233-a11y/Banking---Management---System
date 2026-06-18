package model;

public class Transaction {
    private long txnId;
    private long accountNo;
    private String txnType;
    private double amount;
    private String description;
    private java.sql.Timestamp txnDate;
    
   
    public Transaction(){

    }
    public Transaction(long txnId, long accountNo, String txnType, double amount, String description, java.sql.Timestamp txnDate){
        this.txnId = txnId;
        this.accountNo = accountNo;
        this.txnType = txnType;
        this.amount = amount;
        this.description = description;
        this.txnDate = txnDate;
    }
    public void setTxnId(long txnId){
        this.txnId = txnId;
    }
    public long getTxnId(){
        return txnId;
    }
    public void setAccountNo(long accountNo){
        this.accountNo = accountNo;
    }
    public long getAccountNo(){
        return accountNo;
    }
    public void setTxnType(String txnType){
        this.txnType = txnType;
    }
    public String getTxnType(){
        return txnType;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }
    public double getAmount(){
        return amount;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public String getDescription(){
        return description;
    }
    public void setTxnDate(java.sql.Timestamp txnDate){
        this.txnDate = txnDate;
    }
    public java.sql.Timestamp getTxnDate(){
        return txnDate;
    }
}
