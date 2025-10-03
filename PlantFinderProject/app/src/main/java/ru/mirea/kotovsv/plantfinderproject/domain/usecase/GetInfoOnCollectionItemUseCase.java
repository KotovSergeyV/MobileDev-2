package ru.mirea.kotovsv.plantfinderproject.domain.usecase;

import ru.mirea.kotovsv.plantfinderproject.domain.model.Plant;
import ru.mirea.kotovsv.plantfinderproject.domain.model.PlantCard;
import ru.mirea.kotovsv.plantfinderproject.domain.repository.PlantRepository;
import ru.mirea.kotovsv.plantfinderproject.domain.repository.PlantsCollectionRepository;

public class GetInfoOnCollectionItemUseCase {
    private PlantsCollectionRepository collectionRepository;
    private PlantRepository plantRepository;

    public GetInfoOnCollectionItemUseCase(PlantsCollectionRepository collectionRepo, PlantRepository plantRepo) {
        this.collectionRepository = collectionRepo;
        this.plantRepository = plantRepo;
    }

    public PlantCard execute(String userLogin, String plantId) {
        if (userLogin == null || userLogin.trim().isEmpty() ||
                plantId == null || plantId.trim().isEmpty()) {
            return null; // Invalid parameters
        }

        // Check if plant exists in user's collection
        if (!collectionRepository.isPlantInCollection(userLogin, plantId)) {
            return null; // Plant not in user's collection
        }

        // Get plant details
        Plant plant = plantRepository.getPlantById(plantId);
        if (plant == null) {
            return null; // Plant not found in catalog
        }

        // Create PlantCard (using plant name as image path for demo)
        String imagePath = "images/" + plant.getName().toLowerCase() + ".jpg";
        return new PlantCard(plant, imagePath);
    }
}