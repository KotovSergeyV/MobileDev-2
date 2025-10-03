package ru.mirea.kotovsv.plantfinderproject.domain.repository;

import java.util.List;

import ru.mirea.kotovsv.plantfinderproject.domain.model.Plant;

public interface PlantRepository {
    Plant getPlantById(String plantId);
    List<Plant> getAllPlants();
    void savePlant(Plant plant);
    void updatePlant(Plant plant);
    void deletePlant(String plantId);
    void clearAllData();
}