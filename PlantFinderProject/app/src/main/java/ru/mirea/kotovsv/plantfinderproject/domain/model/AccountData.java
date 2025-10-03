package ru.mirea.kotovsv.plantfinderproject.domain.model;

import java.util.List;

public class AccountData {
    private List<User> testAccounts;

    public List<User> getTestAccounts() { return testAccounts; }
    public void setTestAccounts(List<User> testAccounts) { this.testAccounts = testAccounts; }
}
