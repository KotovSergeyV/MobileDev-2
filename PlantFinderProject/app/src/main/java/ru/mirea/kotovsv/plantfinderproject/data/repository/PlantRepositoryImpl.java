package ru.mirea.kotovsv.plantfinderproject.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ru.mirea.kotovsv.plantfinderproject.domain.model.Plant;
import ru.mirea.kotovsv.plantfinderproject.domain.repository.PlantRepository;

public class PlantRepositoryImpl implements PlantRepository {
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "PlantsPrefs";
    private static final String KEY_PLANTS = "plants";
    private Gson gson = new Gson();

    public PlantRepositoryImpl(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        initializeSampleData();
    }

    private void initializeSampleData() {
        if (sharedPreferences.getString(KEY_PLANTS, null) == null) {
            // Add some sample plants
            Map<String, Plant> samplePlants = new HashMap<>();
            samplePlants.put("1", new Plant("1", "Rose", "Beautiful flowering plant", "Roses need plenty of sunlight"));
            samplePlants.put("2", new Plant("2", "Tulip", "Spring blooming flower", "Tulips grow from bulbs"));
            samplePlants.put("3", new Plant("3", "Oak Tree", "Large deciduous tree", "Oak trees can live for centuries"));

            savePlantsToStorage(samplePlants);
        }
    }

    @Override
    public Plant getPlantById(String plantId) {
        Map<String, Plant> plants = getPlantsFromStorage();
        return plants.get(plantId);
    }

    @Override
    public List<Plant> getAllPlants() {
        Map<String, Plant> plants = getPlantsFromStorage();
        return new ArrayList<>(plants.values());
    }

    @Override
    public void savePlant(Plant plant) {
        Map<String, Plant> plants = getPlantsFromStorage();
        plants.put(plant.getId(), plant);
        savePlantsToStorage(plants);
    }

    @Override
    public void updatePlant(Plant plant) {
        savePlant(plant); // Same as save for HashMap
    }

    @Override
    public void deletePlant(String plantId) {
        Map<String, Plant> plants = getPlantsFromStorage();
        plants.remove(plantId);
        savePlantsToStorage(plants);
    }

    private Map<String, Plant> getPlantsFromStorage() {
        String plantsJson = sharedPreferences.getString(KEY_PLANTS, "{}");
        Type type = new TypeToken<Map<String, Plant>>(){}.getType();
        Map<String, Plant> plants = gson.fromJson(plantsJson, type);
        return plants != null ? plants : new HashMap<>();
    }

    private void savePlantsToStorage(Map<String, Plant> plants) {
        String plantsJson = gson.toJson(plants);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_PLANTS, plantsJson);
        editor.apply();
    }




    @Override
    public void clearAllData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(KEY_PLANTS);
        editor.apply();
        initializeSampleData();
    }
}