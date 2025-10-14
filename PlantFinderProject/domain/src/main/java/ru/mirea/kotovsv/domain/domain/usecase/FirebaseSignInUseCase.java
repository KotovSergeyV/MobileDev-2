package ru.mirea.kotovsv.domain.domain.usecase;

import ru.mirea.kotovsv.domain.domain.repository.FirebaseAuthRepository;

public class FirebaseSignInUseCase {
    private FirebaseAuthRepository authRepository;

    public FirebaseSignInUseCase(FirebaseAuthRepository repository) {
        this.authRepository = repository;
    }

    public void execute(String email, String password, FirebaseAuthRepository.AuthCallback callback) {
        if (email == null || email.trim().isEmpty()) {
            callback.onError("Email cannot be empty");
            return;
        }
        if (password == null || password.trim().isEmpty()) {
            callback.onError("Password cannot be empty");
            return;
        }

        authRepository.signInWithEmail(email, password, callback);
    }
}