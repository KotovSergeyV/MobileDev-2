package ru.mirea.kotovsv.plantfinderproject.domain.model;

public class Plant {
    private String id;
    private String name;
    private String description;
    private String info;

    public Plant(String id, String name, String description, String info) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.info = info;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getInfo() { return info; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setInfo(String info) { this.info = info; }
}