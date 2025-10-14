package ru.mirea.Kotov.Lesson9;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import ru.mirea.Kotov.Lesson9.data.repository.MovieRepositoryImpl;
import ru.mirea.Kotov.Lesson9.data.storage.MovieStorage;
import ru.mirea.Kotov.Lesson9.data.storage.SharedPrefs.SharedPrefMovieStorage;
import ru.mirea.Kotov.Lesson9.databinding.ActivityMainBinding;
import ru.mirea.Kotov.Lesson9.domain.model.Movie;
import ru.mirea.Kotov.Lesson9.domain.repository.MovieRepository;
import ru.mirea.Kotov.Lesson9.domain.usecase.GetFavoriteFilmUseCase;
import ru.mirea.Kotov.Lesson9.domain.usecase.SaveMovieToFavoriteUseCase;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    MovieStorage sharedPrefMovieStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding	= ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sharedPrefMovieStorage = new SharedPrefMovieStorage(this);
        MovieRepository movieRepository = new MovieRepositoryImpl(sharedPrefMovieStorage);


        binding.saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public	void onClick(View v) {
                Log.e("logged", binding.movieName.getText().toString());
                Boolean result = new SaveMovieToFavoriteUseCase(movieRepository).execute(new Movie(1,
                        binding.movieName.getText().toString()));
                binding.viewName.setText(String.format("Saved result: %s", result));
            }
        });

        binding.showButton.setOnClickListener(new	View.OnClickListener()	{
            @Override
            public	void	onClick(View	v)
            {
                Movie moview = new GetFavoriteFilmUseCase(movieRepository).execute();
                binding.viewName.setText(String.format("Loaded: %s",
                        moview.getName()));
            }
        });
    }
}