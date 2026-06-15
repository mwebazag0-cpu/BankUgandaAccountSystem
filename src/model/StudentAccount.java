package model;

public class StudentAccount extends Account {
    
    @Override
    public double minimumDeposit() {
        return 10000.0;
    }
    
    @Override
    public String getAccountType() {
        return "Student";
    }
}