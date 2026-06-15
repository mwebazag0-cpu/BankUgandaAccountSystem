package model;

public class JointAccount extends Account {

    @Override
    public double minimumDeposit() {
        return 100000;
    }
}