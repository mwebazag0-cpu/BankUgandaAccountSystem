package model;

public class CurrentAccount extends Account {

    @Override
    public double minimumDeposit() {
        return 200000;
    }
}