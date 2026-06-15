package model;

public abstract class Account {
    protected String accountNumber;
    protected String accountType;
    protected double balance;
    
    public Account() {
        this.balance = 0.0;
    }
    
    /**
     * Returns the minimum opening deposit required for this account type.
     */
    public abstract double minimumDeposit();
    
    /**
     * Returns the account type name.
     */
    public abstract String getAccountType();
    
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    
    public void deposit(double amount) {
        if (amount > 0) this.balance += amount;
    }
    
    @Override
    public String toString() {
        return getAccountType() + " | Min Deposit: " + String.format("%,.0f", minimumDeposit()) + " UGX";
    }
}