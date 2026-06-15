package model;

public class CurrentAccount extends Account {
    
    @Override
    public double minimumDeposit() {
        return 200000.0;
    }
    
    @Override
    public String getAccountType() {
        return "Current";
    }
}