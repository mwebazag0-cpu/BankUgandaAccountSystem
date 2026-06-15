package model;

public class SavingsAccount extends Account {
    
    @Override
    public double minimumDeposit() {
        return 50000.0;
    }
    
    @Override
    public String getAccountType() {
        return "Savings";
    }
}