package ru.mirea.kotovsv.domain.domain.repository;

import android.content.Context;

import ru.mirea.kotovsv.domain.domain.model.Movie;

public interface MovieRepository {

    public boolean saveMovie(Movie movie);
    public Movie getMovie();
}
