package software.ulpgc.kata3.application;

import software.ulpgc.kata3.Model.Movie;

public interface MovieParser {
    Movie from(String movieString);
}
