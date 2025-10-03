package ru.mirea.kotovsv.plantfinderproject.data.repository;

import ru.mirea.kotovsv.plantfinderproject.domain.model.UserPlantCollection;
import ru.mirea.kotovsv.plantfinderproject.domain.repository.PlantsCollectionRepository;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlantsCollectionRepositoryImpl implements PlantsCollectionRepository {
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "UserCollectionsPrefs";
    private static final String KEY_COLLECTIONS = "user_collections";
    private Gson gson = new Gson();

    public PlantsCollectionRepositoryImpl(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public void savePlantToCollection(String userLogin, String plantId) {
        Map<String, List<String>> userCollections = getUserCollectionsFromStorage();

        List<String> userPlants = userCollections.get(userLogin);
        if (userPlants == null) {
            userPlants = new ArrayList<>();
        }

        if (!userPlants.contains(plantId)) {
            userPlants.add(plantId);
            userCollections.put(userLogin, userPlants);
            saveUserCollectionsToStorage(userCollections);
        }
    }

    @Override
    public void removePlantFromCollection(String userLogin, String plantId) {
        Map<String, List<String>> userCollections = getUserCollectionsFromStorage();

        List<String> userPlants = userCollections.get(userLogin);
        if (userPlants != null) {
            userPlants.remove(plantId);
            userCollections.put(userLogin, userPlants);
            saveUserCollectionsToStorage(userCollections);
        }
    }

    @Override
    public List<String> getUserPlantIds(String userLogin) {
        Map<String, List<String>> userCollections = getUserCollectionsFromStorage();
        List<String> userPlants = userCollections.get(userLogin);
        return userPlants != null ? new ArrayList<>(userPlants) : new ArrayList<>();
    }

    @Override
    public boolean isPlantInCollection(String userLogin, String plantId) {
        List<String> userPlants = getUserPlantIds(userLogin);
        return userPlants.contains(plantId);
    }

    @Override
    public UserPlantCollection getCollectionItem(String userLogin, String plantId) {
        if (isPlantInCollection(userLogin, plantId)) {
            return new UserPlantCollection(userLogin, plantId, "2024-01-01");
        }
        return null;
    }

    private Map<String, List<String>> getUserCollectionsFromStorage() {
        String collectionsJson = sharedPreferences.getString(KEY_COLLECTIONS, "{}");
        Type type = new TypeToken<Map<String, List<String>>>(){}.getType();
        Map<String, List<String>> collections = gson.fromJson(collectionsJson, type);
        return collections != null ? collections : new HashMap<>();
    }

    private void saveUserCollectionsToStorage(Map<String, List<String>> collections) {
        String collectionsJson = gson.toJson(collections);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_COLLECTIONS, collectionsJson);
        editor.apply();
    }


    @Override
    public void clearAllData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(KEY_COLLECTIONS);
        editor.apply();
    }
}