package ru.mirea.kotovsv.plantfinderproject.domain.usecase;

import ru.mirea.kotovsv.plantfinderproject.domain.repository.AccountRepository;

public class SignUpUseCase {
    private AccountRepository accountRepository;

    public SignUpUseCase(AccountRepository repository) {
        accountRepository = repository;
    }

    public int execute(String login, String password) {
        if (login == null || login.trim().isEmpty()) {
            return -3; // Invalid login
        }
        if (password == null || password.trim().isEmpty()) {
            return -4; // Invalid password
        }

        if (accountRepository.accountExists(login)) {
            return -2; // Account already exists - MUST BE -2
        }

        accountRepository.saveAccount(login, password);
        return 1; // Success
    }
}