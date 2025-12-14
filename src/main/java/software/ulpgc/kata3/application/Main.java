package software.ulpgc.kata3.application;

import software.ulpgc.kata3.Model.Movie;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RemoteMovieLoader movieLoader = new RemoteMovieLoader();
        List<Movie> movies = movieLoader.loadAll();
        for (Movie movie : movies) {
            System.out.println(movie);
        }

    }
}
