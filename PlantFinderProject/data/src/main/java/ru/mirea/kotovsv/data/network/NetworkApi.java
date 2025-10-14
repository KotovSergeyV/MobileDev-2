package ru.mirea.kotovsv.data.network;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ru.mirea.kotovsv.domain.domain.model.Plant;

public class NetworkApi {
    private ExecutorService executor;

    public NetworkApi() {
        this.executor = Executors.newFixedThreadPool(4);
    }

    // Имитация сетевого запроса для получения растений
    public Future<List<Plant>> fetchPlantsFromNetwork() {
        return executor.submit(new Callable<List<Plant>>() {
            @Override
            public List<Plant> call() throws Exception {

                Thread.sleep(2000);

                // Замокированные данные растений
                List<Plant> plants = new ArrayList<>();
                plants.add(new Plant("net_1", "Orchid", "Exotic flowering plant",
                        "Orchids require specific humidity conditions"));
                plants.add(new Plant("net_2", "Sunflower", "Tall annual plant",
                        "Sunflowers follow the sun movement"));
                plants.add(new Plant("net_3", "Lavender", "Fragrant herb",
                        "Lavender is used in aromatherapy"));
                plants.add(new Plant("net_4", "Cactus", "Desert plant",
                        "Cacti store water in their stems"));
                plants.add(new Plant("net_5", "Bamboo", "Fast-growing plant",
                        "Bamboo is one of the fastest-growing plants"));

                return plants;
            }
        });
    }

    // Имитация поиска растений по названию
    public Future<List<Plant>> searchPlants(String query) {
        return executor.submit(new Callable<List<Plant>>() {
            @Override
            public List<Plant> call() throws Exception {
                // Имитация сетевой задержки
                Thread.sleep(1000);

                List<Plant> allPlants = fetchPlantsFromNetwork().get();
                List<Plant> results = new ArrayList<>();

                for (Plant plant : allPlants) {
                    if (plant.getName().toLowerCase().contains(query.toLowerCase())) {
                        results.add(plant);
                    }
                }

                return results;
            }
        });
    }

    // Имитация получения деталей растения по ID
    public Future<Plant> getPlantDetails(String plantId) {
        return executor.submit(new Callable<Plant>() {
            @Override
            public Plant call() throws Exception {

                Thread.sleep(800);

                List<Plant> allPlants = fetchPlantsFromNetwork().get();
                for (Plant plant : allPlants) {
                    if (plant.getId().equals(plantId)) {
                        return plant;
                    }
                }

                throw new Exception("Plant not found");
            }
        });
    }

    public void shutdown() {
        executor.shutdown();
    }
}