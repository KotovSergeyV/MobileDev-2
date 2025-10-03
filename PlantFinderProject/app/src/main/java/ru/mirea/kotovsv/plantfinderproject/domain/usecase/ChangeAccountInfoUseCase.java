package ru.mirea.kotovsv.plantfinderproject.domain.usecase;

import ru.mirea.kotovsv.plantfinderproject.domain.repository.AccountRepository;

public class ChangeAccountInfoUseCase {
    private AccountRepository accountRepository;

    public ChangeAccountInfoUseCase(AccountRepository repository) {
        accountRepository = repository;
    }

    public int changePassword(String login, String oldPassword, String newPassword) {
        if (login == null || login.trim().isEmpty()) {
            return -3; // Invalid login
        }
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return -4; // Invalid new password
        }

        if (!accountRepository.accountExists(login)) {
            return 0; // Account not found
        }

        String storedPassword = accountRepository.getPassword(login);
        if (!storedPassword.equals(oldPassword)) {
            return -1; // Old password is incorrect
        }

        accountRepository.updateAccount(login, newPassword);
        return 1; // Success
    }

    public int changeLogin(String oldLogin, String newLogin, String password) {
        if (oldLogin == null || oldLogin.trim().isEmpty()) {
            return -3; // Invalid old login
        }
        if (newLogin == null || newLogin.trim().isEmpty()) {
            return -4; // Invalid new login
        }
        if (oldLogin.equals(newLogin)) {
            return -5; // Logins are the same
        }

        if (!accountRepository.accountExists(oldLogin)) {
            return 0; // Old account not found
        }

        String storedPassword = accountRepository.getPassword(oldLogin);
        if (!storedPassword.equals(password)) {
            return -1; // Password is incorrect
        }

        if (accountRepository.accountExists(newLogin)) {
            return -2; // New login already taken
        }

        // Move account to new login
        accountRepository.saveAccount(newLogin, password);
        accountRepository.deleteAccount(oldLogin);

        return 1; // Success
    }
}
