package model;

public class FixedDepositAccount extends Account {
    
    @Override
    public double minimumDeposit() {
        return 1000000.0;
    }
    
    @Override
    public String getAccountType() {
        return "Fixed Deposit";
    }
}