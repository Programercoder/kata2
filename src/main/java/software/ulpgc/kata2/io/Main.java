package software.ulpgc.kata2.io;

import software.ulpgc.kata2.model.Movie;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RemoteMovieLoader loader = new RemoteMovieLoader();
        List<Movie> movies = loader.loadAll();
        IO.println(movies.size());

        for (Movie movie : movies) {
            IO.println(movie);
        }
    }
}
