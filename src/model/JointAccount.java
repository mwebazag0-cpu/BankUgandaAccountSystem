package model;

public class JointAccount extends Account {
    
    @Override
    public double minimumDeposit() {
        return 100000.0;
    }
    
    @Override
    public String getAccountType() {
        return "Joint";
    }
}