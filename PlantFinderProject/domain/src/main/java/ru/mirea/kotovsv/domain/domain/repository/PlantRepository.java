package ru.mirea.kotovsv.domain.domain.repository;

import java.util.List;

import ru.mirea.kotovsv.domain.domain.model.Plant;

public interface PlantRepository {
    Plant getPlantById(String plantId);
    List<Plant> getAllPlants();
    void savePlant(Plant plant);
    void updatePlant(Plant plant);
    void deletePlant(String plantId);
    void clearAllData();

    List<Plant> searchPlants(String query);
}