package ru.mirea.kotovsv.data.data.storage;

import ru.mirea.kotovsv.data.data.storage.Models.Movie;

public interface MovieStorage {
    public Movie get();
    public boolean save(Movie movie);
}


