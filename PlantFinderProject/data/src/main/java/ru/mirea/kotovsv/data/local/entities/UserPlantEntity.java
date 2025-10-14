package ru.mirea.kotovsv.data.local.entities;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_plants")
public class UserPlantEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String userLogin;
    public String plantId;
    public String collectionDate;

    public UserPlantEntity(String userLogin, String plantId, String collectionDate) {
        this.userLogin = userLogin;
        this.plantId = plantId;
        this.collectionDate = collectionDate;
    }
}