package ru.mirea.kotovsv.data.repository;

import ru.mirea.kotovsv.domain.domain.model.UserPlantCollection;
import ru.mirea.kotovsv.domain.domain.repository.PlantsCollectionRepository;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;



import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ru.mirea.kotovsv.data.local.database.AppDatabase;
import ru.mirea.kotovsv.data.local.entities.UserPlantEntity;

public class PlantsCollectionRepositoryImpl implements PlantsCollectionRepository {
    private AppDatabase database;
    private ExecutorService executor;

    public PlantsCollectionRepositoryImpl(Context context) {
        this.database = AppDatabase.getInstance(context);
        this.executor = Executors.newSingleThreadExecutor();
    }

    @Override
    public void savePlantToCollection(String userLogin, String plantId) {
        executor.execute(() -> {
            UserPlantEntity existing = database.userPlantDao()
                    .getPlantFromCollection(userLogin, plantId);

            if (existing == null) {
                String currentDate = java.time.LocalDate.now().toString();
                UserPlantEntity newPlant = new UserPlantEntity(userLogin, plantId, currentDate);
                database.userPlantDao().insert(newPlant);
            }
        });
    }

    @Override
    public void removePlantFromCollection(String userLogin, String plantId) {
        executor.execute(() -> {
            database.userPlantDao().removePlantFromCollection(userLogin, plantId);
        });
    }

    @Override
    public List<String> getUserPlantIds(String userLogin) {
        try {
            List<UserPlantEntity> userPlants = database.userPlantDao().getUserPlants(userLogin);
            List<String> plantIds = new ArrayList<>();
            for (UserPlantEntity entity : userPlants) {
                plantIds.add(entity.plantId);
            }
            return plantIds;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean isPlantInCollection(String userLogin, String plantId) {
        try {
            UserPlantEntity entity = database.userPlantDao()
                    .getPlantFromCollection(userLogin, plantId);
            return entity != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public UserPlantCollection getCollectionItem(String userLogin, String plantId) {
        try {
            UserPlantEntity entity = database.userPlantDao()
                    .getPlantFromCollection(userLogin, plantId);
            if (entity != null) {
                return new UserPlantCollection(entity.userLogin, entity.plantId, entity.collectionDate);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void clearAllData() {
        executor.execute(() -> {
            database.userPlantDao().clearAll();
        });
    }
}