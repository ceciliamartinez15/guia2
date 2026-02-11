package service;

import domain.Movie;

public interface MovieService {
    Movie findMovieById(final Long id);
}