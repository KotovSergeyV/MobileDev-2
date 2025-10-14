package ru.mirea.kotovsv.data.data.repository;

import android.annotation.SuppressLint;

import java.time.LocalDate;

import ru.mirea.kotovsv.data.data.storage.MovieStorage;
import ru.mirea.kotovsv.domain.domain.repository.MovieRepository;

public class MovieRepositoryImpl implements MovieRepository {

    MovieStorage sharedPrefMovieStorage;
    public MovieRepositoryImpl(MovieStorage storage)
    {
        sharedPrefMovieStorage = storage;
    }


    @SuppressLint("CommitPrefEdits")
    @Override
    public boolean saveMovie(ru.mirea.kotovsv.domain.domain.model.Movie movie){
        sharedPrefMovieStorage.save(mapToStorage(movie));
        return true;
    }
    @Override
    public ru.mirea.kotovsv.domain.domain.model.Movie getMovie(){
        ru.mirea.kotovsv.data.data.storage.Models.Movie movie = sharedPrefMovieStorage.get();
        return mapToDomain(movie);
    }
    private ru.mirea.kotovsv.data.data.storage.Models.Movie mapToStorage(ru.mirea.kotovsv.domain.domain.model.Movie movie){
        String name = movie.getName();
        return new ru.mirea.kotovsv.data.data.storage.Models.Movie(2, name, LocalDate.now().toString());
    }
    private ru.mirea.kotovsv.domain.domain.model.Movie mapToDomain(ru.mirea.kotovsv.data.data.storage.Models.Movie movie){
        String name = movie.getName();
        return new ru.mirea.kotovsv.domain.domain.model.Movie(movie.getId(),
                movie.getName());
    }
}