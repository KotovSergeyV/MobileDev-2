package ru.mirea.kotovsv.data.local.dao;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import java.util.List;

import ru.mirea.kotovsv.data.local.entities.UserPlantEntity;

@Dao
public interface UserPlantDao {

    @Insert
    void insert(UserPlantEntity userPlant);

    @Delete
    void delete(UserPlantEntity userPlant);

    @Query("SELECT * FROM user_plants WHERE userLogin = :userLogin")
    List<UserPlantEntity> getUserPlants(String userLogin);

    @Query("SELECT * FROM user_plants WHERE userLogin = :userLogin AND plantId = :plantId")
    UserPlantEntity getPlantFromCollection(String userLogin, String plantId);

    @Query("DELETE FROM user_plants WHERE userLogin = :userLogin AND plantId = :plantId")
    void removePlantFromCollection(String userLogin, String plantId);

    @Query("DELETE FROM user_plants")
    void clearAll();
}