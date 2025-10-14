package ru.mirea.kotovsv.domain.domain.usecase;


import ru.mirea.kotovsv.domain.domain.repository.FirebaseAuthRepository;

public class FirebaseSignUpUseCase {
    private FirebaseAuthRepository authRepository;

    public FirebaseSignUpUseCase(FirebaseAuthRepository repository) {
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
        if (password.length() < 6) {
            callback.onError("Password must be at least 6 characters");
            return;
        }

        authRepository.signUpWithEmail(email, password, callback);
    }
}