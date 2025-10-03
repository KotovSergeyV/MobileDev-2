package ru.mirea.kotovsv.plantfinderproject.domain.model;

public class UserPlantCollection {
    private String userLogin;
    private String plantId;
    private String collectionDate;

    public UserPlantCollection(String userLogin, String plantId, String collectionDate) {
        this.userLogin = userLogin;
        this.plantId = plantId;
        this.collectionDate = collectionDate;
    }

    // Getters
    public String getUserLogin() { return userLogin; }
    public String getPlantId() { return plantId; }
    public String getCollectionDate() { return collectionDate; }
}