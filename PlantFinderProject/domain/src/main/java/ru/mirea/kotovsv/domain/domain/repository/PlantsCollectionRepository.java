package ru.mirea.kotovsv.domain.domain.repository;

import java.util.List;

import ru.mirea.kotovsv.domain.domain.model.UserPlantCollection;

public interface PlantsCollectionRepository {
    void savePlantToCollection(String userLogin, String plantId);
    void removePlantFromCollection(String userLogin, String plantId);
    List<String> getUserPlantIds(String userLogin);
    boolean isPlantInCollection(String userLogin, String plantId);
    UserPlantCollection getCollectionItem(String userLogin, String plantId);

    void clearAllData();
}