package ru.mirea.kotovsv.data.repository;

import android.content.Context;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ru.mirea.kotovsv.data.network.NetworkApi;
import ru.mirea.kotovsv.domain.domain.model.Plant;
import ru.mirea.kotovsv.domain.domain.repository.PlantRepository;

public class PlantRepositoryImpl implements PlantRepository {
    private NetworkApi networkApi;
    private ExecutorService executor;
    private Map<String, Plant> localCache;

    public PlantRepositoryImpl(Context context) {
        this.networkApi = new NetworkApi();
        this.executor = Executors.newSingleThreadExecutor();
        this.localCache = new HashMap<>();
        initializeLocalData();
    }

    private void initializeLocalData() {
        // Локальные данные fallback
        localCache.put("1", new Plant("1", "Rose", "Beautiful flowering plant", "Roses need plenty of sunlight"));
        localCache.put("2", new Plant("2", "Tulip", "Spring blooming flower", "Tulips grow from bulbs"));
        localCache.put("3", new Plant("3", "Oak Tree", "Large deciduous tree", "Oak trees can live for centuries"));
    }

    @Override
    public Plant getPlantById(String plantId) {
        Plant localPlant = localCache.get(plantId);
        if (localPlant != null) {
            return localPlant;
        }

        try {
            Future<Plant> future = networkApi.getPlantDetails(plantId);
            Plant networkPlant = future.get();
            if (networkPlant != null) {
                // Сохраняем в локальный кэш
                localCache.put(plantId, networkPlant);
                return networkPlant;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Plant> getAllPlants() {
        List<Plant> allPlants = new ArrayList<>();

        allPlants.addAll(localCache.values());

        executor.execute(() -> {
            try {
                Future<List<Plant>> future = networkApi.fetchPlantsFromNetwork();
                List<Plant> networkPlants = future.get();

                for (Plant plant : networkPlants) {
                    if (!localCache.containsKey(plant.getId())) {
                        localCache.put(plant.getId(), plant);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return allPlants;
    }

    @Override
    public void savePlant(Plant plant) {
        localCache.put(plant.getId(), plant);
    }

    @Override
    public void updatePlant(Plant plant) {
        savePlant(plant);
    }

    @Override
    public void deletePlant(String plantId) {
        localCache.remove(plantId);
    }

    @Override
    public void clearAllData() {
        localCache.clear();
        initializeLocalData();
    }

    public List<Plant> searchPlants(String query) {
        List<Plant> results = new ArrayList<>();


        for (Plant plant : localCache.values()) {
            if (plant.getName().toLowerCase().contains(query.toLowerCase())) {
                results.add(plant);
            }
        }

        executor.execute(() -> {
            try {
                Future<List<Plant>> future = networkApi.searchPlants(query);
                List<Plant> networkResults = future.get();

                // Добавляем уникальные результаты из сети
                for (Plant plant : networkResults) {
                    boolean exists = false;
                    for (Plant localPlant : results) {
                        if (localPlant.getId().equals(plant.getId())) {
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) {
                        results.add(plant);
                        localCache.put(plant.getId(), plant);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return results;
    }
}