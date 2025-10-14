package ru.mirea.kotovsv.domain.domain.repository;


public interface FirebaseAuthRepository {
    void signInWithEmail(String email, String password, AuthCallback callback);
    void signUpWithEmail(String email, String password, AuthCallback callback);
    void signOut();
    boolean isUserLoggedIn();
    String getCurrentUserId();

    interface AuthCallback {
        void onSuccess(String userId);
        void onError(String errorMessage);
    }
}