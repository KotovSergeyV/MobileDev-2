package ru.mirea.kotovsv.domain.domain.usecase;

import ru.mirea.kotovsv.domain.domain.model.Movie;
import ru.mirea.kotovsv.domain.domain.repository.MovieRepository;

public class SaveMovieToFavoriteUseCase {
    private MovieRepository movieRepository;
    public SaveMovieToFavoriteUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    public boolean execute(Movie movie){
        return movieRepository.saveMovie(movie);
    }
}