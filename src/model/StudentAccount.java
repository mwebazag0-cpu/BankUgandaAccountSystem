package model;

public class StudentAccount extends Account {

    @Override
    public double minimumDeposit() {
        return 10000;
    }
}