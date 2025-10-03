package ru.mirea.kotovsv.plantfinderproject.data.repository;

import ru.mirea.kotovsv.plantfinderproject.domain.repository.AccountRepository;

import android.content.Context;
import android.content.SharedPreferences;

import android.content.Context;
import android.content.SharedPreferences;

public class AccountRepositoryImpl implements AccountRepository {
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "AccountPrefs";

    public AccountRepositoryImpl(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public boolean accountExists(String login) {
        return sharedPreferences.contains(login);
    }

    @Override
    public String getPassword(String login) {
        return sharedPreferences.getString(login, null);
    }

    @Override
    public void saveAccount(String login, String password) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(login, password);
        editor.apply();
    }

    @Override
    public void updateAccount(String login, String newPassword) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(login, newPassword);
        editor.apply();
    }

    @Override
    public void deleteAccount(String login) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(login);
        editor.apply();
    }




    //TEST
    @Override
    public void clearAllData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}