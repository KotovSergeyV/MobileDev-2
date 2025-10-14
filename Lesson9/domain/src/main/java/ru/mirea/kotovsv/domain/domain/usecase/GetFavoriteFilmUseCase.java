package ru.mirea.kotovsv.domain.domain.usecase;

import ru.mirea.kotovsv.domain.domain.model.Movie;
import ru.mirea.kotovsv.domain.domain.repository.MovieRepository;

public class GetFavoriteFilmUseCase {
    private MovieRepository movieRepository;
    public GetFavoriteFilmUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    public Movie execute(){
        return movieRepository.getMovie();
    }
}