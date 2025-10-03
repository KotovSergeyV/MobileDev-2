package ru.mirea.kotovsv.plantfinderproject.domain.repository;

public interface AccountRepository {

    boolean accountExists(String login);
    String getPassword(String login);
    void saveAccount(String login, String password);
    void updateAccount(String login, String newPassword);
    void deleteAccount(String login);




//TEST
    void clearAllData();
}
