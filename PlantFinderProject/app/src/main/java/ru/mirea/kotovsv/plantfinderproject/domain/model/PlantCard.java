package ru.mirea.kotovsv.plantfinderproject.domain.model;

public class PlantCard {
    private Plant plant;
    private String imagePath;

    public PlantCard(Plant plant, String imagePath) {
        this.plant = plant;
        this.imagePath = imagePath;
    }

    // Getters and setters
    public Plant getPlant() { return plant; }
    public String getImagePath() { return imagePath; }

    public void setPlant(Plant plant) { this.plant = plant; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}