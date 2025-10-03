package ru.mirea.kotovsv.plantfinderproject.domain.usecase;

import ru.mirea.kotovsv.plantfinderproject.domain.repository.PlantsCollectionRepository;

public class SavePlantToCollectionUseCase {
    private PlantsCollectionRepository collectionRepository;

    public SavePlantToCollectionUseCase(PlantsCollectionRepository repository) {
        this.collectionRepository = repository;
    }

    public int execute(String userLogin, String plantId) {
        if (userLogin == null || userLogin.trim().isEmpty()) {
            return -1; // Invalid user login
        }
        if (plantId == null || plantId.trim().isEmpty()) {
            return -2; // Invalid plant ID
        }

        if (collectionRepository.isPlantInCollection(userLogin, plantId)) {
            return -3; // Plant already in collection
        }

        collectionRepository.savePlantToCollection(userLogin, plantId);
        return 1; // Success
    }
}