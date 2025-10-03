package ru.mirea.kotovsv.plantfinderproject.domain.usecase;

import ru.mirea.kotovsv.plantfinderproject.domain.repository.AccountRepository;

public class SignInUseCase {
    private AccountRepository accountRepository;

    public SignInUseCase(AccountRepository repository) {
        accountRepository = repository;
    }

    public int execute(String login, String password) {
        if (login == null || login.trim().isEmpty()) {
            return -3; // Invalid login
        }
        if (password == null || password.trim().isEmpty()) {
            return -4; // Invalid password
        }

        if (!accountRepository.accountExists(login)) {
            return 0; // Account not found
        }

        String storedPassword = accountRepository.getPassword(login);
        if (storedPassword.equals(password)) {
            return 1; // Success
        } else {
            return -1; // Wrong password - MUST BE -1
        }
    }
}