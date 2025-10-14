package ru.mirea.kotovsv.plantfinderproject;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import ru.mirea.kotovsv.data.repository.AccountRepositoryImpl;
import ru.mirea.kotovsv.data.repository.PlantRepositoryImpl;
import ru.mirea.kotovsv.data.repository.PlantsCollectionRepositoryImpl;

import ru.mirea.kotovsv.domain.domain.model.PlantCard;
import ru.mirea.kotovsv.domain.domain.repository.AccountRepository;
import ru.mirea.kotovsv.domain.domain.repository.PlantRepository;
import ru.mirea.kotovsv.domain.domain.repository.PlantsCollectionRepository;
import ru.mirea.kotovsv.domain.domain.usecase.ChangeAccountInfoUseCase;
import ru.mirea.kotovsv.domain.domain.usecase.GetInfoOnCollectionItemUseCase;
import ru.mirea.kotovsv.domain.domain.usecase.SavePlantToCollectionUseCase;
import ru.mirea.kotovsv.domain.domain.usecase.SignInUseCase;
import ru.mirea.kotovsv.domain.domain.usecase.SignUpUseCase;

public class MainActivity extends AppCompatActivity {

    // Users
    private SignInUseCase signInUseCase;
    private SignUpUseCase signUpUseCase;
    private ChangeAccountInfoUseCase changeAccountInfoUseCase;
    private AccountRepository accountRepository;

    // Plants
    private PlantRepository plantRepository;
    private PlantsCollectionRepository collectionRepository;
    private SavePlantToCollectionUseCase savePlantUseCase;
    private GetInfoOnCollectionItemUseCase getPlantInfoUseCase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Account repositories and use cases
        accountRepository = new AccountRepositoryImpl(this);
        signUpUseCase = new SignUpUseCase(accountRepository);
        signInUseCase = new SignInUseCase(accountRepository);
        changeAccountInfoUseCase = new ChangeAccountInfoUseCase(accountRepository);

        Button AcsTestBtn = findViewById(R.id.TestBtn_SignIn);
        AcsTestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                runAllLoginTests();
            }
        });

        Button authTestBtn = findViewById(R.id.auth_test_btn);
        authTestBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AuthActivity.class);
            startActivity(intent);
        });

        // Initialize Plant repositories and use cases
        plantRepository = new PlantRepositoryImpl(this);
        collectionRepository = new PlantsCollectionRepositoryImpl(this);

        savePlantUseCase = new SavePlantToCollectionUseCase(collectionRepository);
        getPlantInfoUseCase = new GetInfoOnCollectionItemUseCase(collectionRepository, plantRepository);

        Button PlantsTestBtn = findViewById(R.id.testBtn_Plants);
        PlantsTestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                testPlantCollection();
            }
        });
    }

    // ... остальные методы остаются без изменений ...
    private void runAllLoginTests() {
        Log.d("Test", "=== STARTING ACCOUNT TESTS ===");

        // Clear previous test data
        accountRepository.clearAllData();

        testSignUp();
        testSignInWithCorrectCredentials();
        testSignInWithWrongPassword();
        testSignInWithNonExistentAccount();
        testChangePassword();
        testChangeLogin();
        testFinalVerification();

        Log.d("Test", "=== ALL TESTS COMPLETED ===");
    }

    private void testSignUp() {
        Log.d("Test", "--- Testing Sign Up ---");

        // First attempt - should succeed
        int signUpResult = signUpUseCase.execute("user1", "pass123");
        Log.d("Test", "First Sign Up: " + getResultMessage(signUpResult));

        // Second attempt with same username - should fail with "Account already exists"
        int duplicateResult = signUpUseCase.execute("user1", "pass123");
        Log.d("Test", "Duplicate Sign Up: " + getResultMessage(duplicateResult));

        // Create another account for testing
        int secondAccountResult = signUpUseCase.execute("testuser", "password123");
        Log.d("Test", "Second Account Sign Up: " + getResultMessage(secondAccountResult));
    }

    private void testSignInWithCorrectCredentials() {
        Log.d("Test", "--- Testing Sign In (Correct) ---");
        int signInResult = signInUseCase.execute("user1", "pass123");
        Log.d("Test", "Sign In user1: " + getResultMessage(signInResult));

        int signInResult2 = signInUseCase.execute("testuser", "password123");
        Log.d("Test", "Sign In testuser: " + getResultMessage(signInResult2));
    }

    private void testSignInWithWrongPassword() {
        Log.d("Test", "--- Testing Sign In (Wrong Password) ---");
        int wrongPasswordResult = signInUseCase.execute("user1", "wrongpass");
        Log.d("Test", "Sign In (Wrong Password): " + getResultMessage(wrongPasswordResult));
    }

    private void testSignInWithNonExistentAccount() {
        Log.d("Test", "--- Testing Sign In (Non-existent) ---");
        int nonExistentResult = signInUseCase.execute("nonexistent", "password");
        Log.d("Test", "Sign In (Non-existent): " + getResultMessage(nonExistentResult));
    }

    private void testChangePassword() {
        Log.d("Test", "--- Testing Password Change ---");

        // First try with wrong old password (should fail)
        int wrongOldPassResult = changeAccountInfoUseCase.changePassword("user1", "wrongpass", "newpass456");
        Log.d("Test", "Change Password (Wrong Old): " + getResultMessage(wrongOldPassResult));

        // Then with correct old password (should succeed)
        int correctPassResult = changeAccountInfoUseCase.changePassword("user1", "pass123", "newpass456");
        Log.d("Test", "Change Password (Correct): " + getResultMessage(correctPassResult));

        // Verify new password works
        int verifyNewPass = signInUseCase.execute("user1", "newpass456");
        Log.d("Test", "Verify New Password: " + getResultMessage(verifyNewPass));

        // Verify old password doesn't work
        int verifyOldPass = signInUseCase.execute("user1", "pass123");
        Log.d("Test", "Verify Old Password: " + getResultMessage(verifyOldPass));
    }

    private void testChangeLogin() {
        Log.d("Test", "--- Testing Login Change ---");

        // First try with wrong password (should fail)
        int wrongPassResult = changeAccountInfoUseCase.changeLogin("user1", "user2", "wrongpass");
        Log.d("Test", "Change Login (Wrong Pass): " + getResultMessage(wrongPassResult));

        // Then with correct password (should succeed)
        int correctResult = changeAccountInfoUseCase.changeLogin("user1", "user2", "newpass456");
        Log.d("Test", "Change Login (Correct): " + getResultMessage(correctResult));

        // Verify old login doesn't work
        int oldLoginResult = signInUseCase.execute("user1", "newpass456");
        Log.d("Test", "Verify Old Login: " + getResultMessage(oldLoginResult));

        // Verify new login works
        int newLoginResult = signInUseCase.execute("user2", "newpass456");
        Log.d("Test", "Verify New Login: " + getResultMessage(newLoginResult));
    }

    private void testFinalVerification() {
        Log.d("Test", "--- Final Verification ---");
        // Verify final credentials
        int finalSignIn = signInUseCase.execute("user2", "newpass456");
        Log.d("Test", "Final Sign In: " + getResultMessage(finalSignIn));
    }

    private String getResultMessage(int result) {
        switch (result) {
            case 1: return "Success";
            case 0: return "Account not found";
            case -1: return "Wrong password";
            case -2: return "Account already exists";
            case -3: return "Invalid login";
            case -4: return "Invalid new login";
            case -5: return "Logins are same";
            case -6: return "Invalid new password";
            default: return "Unknown result: " + result;
        }
    }

    private void testPlantCollection() {
        Log.d("Test", "=== STARTING PLANTS TESTS ===");

        // Clear previous plant test data
        plantRepository.clearAllData();
        collectionRepository.clearAllData();

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String testUser = "user1";

        // Test saving plants to collection
        int saveResult1 = savePlantUseCase.execute(testUser, "1");
        Log.d("PlantTest", "Save Rose: " + getSaveResultMessage(saveResult1));

        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int saveResult2 = savePlantUseCase.execute(testUser, "2");
        Log.d("PlantTest", "Save Tulip: " + getSaveResultMessage(saveResult2));

        // Try to save duplicate
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int saveResult3 = savePlantUseCase.execute(testUser, "1");
        Log.d("PlantTest", "Save Rose again: " + getSaveResultMessage(saveResult3));

        // Test getting plant info from collection
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        PlantCard roseCard = getPlantInfoUseCase.execute(testUser, "1");
        if (roseCard != null) {
            Log.d("PlantTest", "Rose info: " + roseCard.getPlant().getName() +
                    " - " + roseCard.getPlant().getDescription() +
                    " - Image: " + roseCard.getImagePath());
        }

        // Test getting plant that's not in collection
        PlantCard oakCard = getPlantInfoUseCase.execute(testUser, "3");
        if (oakCard == null) {
            Log.d("PlantTest", "Oak tree correctly not found in collection");
        }

        // Get user's collection
        List<String> userPlants = collectionRepository.getUserPlantIds(testUser);
        Log.d("PlantTest", "User's plants: " + userPlants.toString());

        Log.d("Test", "=== PLANTS TESTS COMPLETED ===");
    }

    private String getSaveResultMessage(int result) {
        switch (result) {
            case 1: return "Success";
            case -1: return "Invalid user login";
            case -2: return "Invalid plant ID";
            case -3: return "Plant already in collection";
            default: return "Unknown result";
        }
    }
}