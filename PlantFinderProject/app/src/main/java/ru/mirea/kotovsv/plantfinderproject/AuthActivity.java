package ru.mirea.kotovsv.plantfinderproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ru.mirea.kotovsv.data.repository.FirebaseAuthRepositoryImpl;
import ru.mirea.kotovsv.domain.domain.repository.FirebaseAuthRepository;
import ru.mirea.kotovsv.domain.domain.usecase.FirebaseSignInUseCase;
import ru.mirea.kotovsv.domain.domain.usecase.FirebaseSignUpUseCase;

public class AuthActivity extends AppCompatActivity {

    private EditText emailEditText, passwordEditText;
    private Button signInButton, signUpButton;
    private ProgressBar progressBar;
    private TextView statusTextView;

    private FirebaseSignInUseCase signInUseCase;
    private FirebaseSignUpUseCase signUpUseCase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        initViews();
        setupUseCases();
        setupClickListeners();
    }

    private void initViews() {
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        signInButton = findViewById(R.id.signInButton);
        signUpButton = findViewById(R.id.signUpButton);
        progressBar = findViewById(R.id.progressBar);
        statusTextView = findViewById(R.id.statusTextView);
    }

    private void setupUseCases() {
        FirebaseAuthRepository authRepository = new FirebaseAuthRepositoryImpl();
        signInUseCase = new FirebaseSignInUseCase(authRepository);
        signUpUseCase = new FirebaseSignUpUseCase(authRepository);
    }

    private void setupClickListeners() {
        signInButton.setOnClickListener(v -> attemptSignIn());
        signUpButton.setOnClickListener(v -> attemptSignUp());
    }

    private void attemptSignIn() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        showLoading(true);
        clearStatus();

        signInUseCase.execute(email, password, new FirebaseAuthRepository.AuthCallback() {
            @Override
            public void onSuccess(String userId) {
                showLoading(false);
                showStatus("Sign in successful!", false);
                Toast.makeText(AuthActivity.this, "Welcome!", Toast.LENGTH_SHORT).show();

                returnToMain();
            }

            @Override
            public void onError(String errorMessage) {
                showLoading(false);
                showStatus("Sign in failed: " + errorMessage, true);
            }
        });
    }

    private void attemptSignUp() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        showLoading(true);
        clearStatus();

        signUpUseCase.execute(email, password, new FirebaseAuthRepository.AuthCallback() {
            @Override
            public void onSuccess(String userId) {
                showLoading(false);
                showStatus("Account created successfully!", false);
                Toast.makeText(AuthActivity.this, "Account created!", Toast.LENGTH_SHORT).show();

                returnToMain();
            }

            @Override
            public void onError(String errorMessage) {
                showLoading(false);
                showStatus("Sign up failed: " + errorMessage, true);
            }
        });
    }

    private void returnToMain() {
        new android.os.Handler().postDelayed(
                () -> {
                    Intent intent = new Intent(AuthActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                },
                1500 // 1.5 second delay
        );
    }

    private void showLoading(boolean loading) {
        progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        signInButton.setEnabled(!loading);
        signUpButton.setEnabled(!loading);
    }

    private void showStatus(String message, boolean isError) {
        statusTextView.setText(message);
        statusTextView.setTextColor(isError ?
                getColor(android.R.color.holo_red_dark) :
                getColor(android.R.color.holo_green_dark));
    }

    private void clearStatus() {
        statusTextView.setText("");
    }
}